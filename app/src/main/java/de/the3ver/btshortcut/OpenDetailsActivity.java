package de.the3ver.btshortcut;

import android.Manifest;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

/** Unsichtbares Sprungbrett: prüft kurz den Zustand, öffnet die Gerätedetails und beendet sich. */
public class OpenDetailsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String address = getIntent().getStringExtra(DetailsLink.EXTRA_ADDRESS);
        boolean permission = checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT)
                == PackageManager.PERMISSION_GRANTED;
        BluetoothAdapter adapter = getSystemService(BluetoothManager.class).getAdapter();
        boolean on = permission && adapter != null && adapter.isEnabled();
        boolean paired = on && isPaired(adapter, address);

        switch (DetailsLink.decide(address, permission, on, paired)) {
            case OPEN_DETAILS -> openDetails(address);
            case NO_PERMISSION -> startActivity(new Intent(this, MainActivity.class));
            case BLUETOOTH_OFF -> toast(R.string.bluetooth_off);
            case NOT_PAIRED -> toast(R.string.not_paired);
            case INVALID_ADDRESS -> toast(R.string.invalid_shortcut);
        }
        finish();
    }

    private static boolean isPaired(BluetoothAdapter adapter, String address) {
        try {
            for (BluetoothDevice d : adapter.getBondedDevices()) {
                if (d.getAddress().equals(address)) return true;
            }
        } catch (SecurityException e) {
            return false;
        }
        return false;
    }

    private void openDetails(String address) {
        Bundle args = new Bundle();
        args.putString(DetailsLink.SETTINGS_EXTRA_ADDRESS, address);
        Intent details = new Intent(DetailsLink.SETTINGS_ACTION)
                .putExtra(DetailsLink.SETTINGS_EXTRA_ADDRESS, address)
                .putExtra(DetailsLink.SETTINGS_EXTRA_FRAGMENT_ARGS, args)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(details);
        } catch (ActivityNotFoundException | SecurityException e) {
            toast(R.string.details_unavailable);
            startActivity(new Intent(Settings.ACTION_BLUETOOTH_SETTINGS)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        }
    }

    private void toast(int text) {
        Toast.makeText(getApplicationContext(), text, Toast.LENGTH_SHORT).show();
    }
}
