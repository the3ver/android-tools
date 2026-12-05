package de.the3ver.btshortcut;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

/** Listet gekoppelte Geräte; ein Tipp legt ein Icon auf den Homescreen. */
public class MainActivity extends Activity {

    private static final int REQUEST_CONNECT = 1;

    private ListView list;
    private TextView empty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        list = findViewById(R.id.devices);
        empty = findViewById(R.id.empty);
        list.setEmptyView(empty);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
            showDevices();
        } else {
            empty.setText(R.string.permission_needed);
            requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT}, REQUEST_CONNECT);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        if (requestCode == REQUEST_CONNECT && results.length > 0
                && results[0] == PackageManager.PERMISSION_GRANTED) {
            showDevices();
        }
    }

    // Aufruf nur nach geprüfter BLUETOOTH_CONNECT-Berechtigung (onResume/onRequestPermissionsResult).
    @SuppressLint("MissingPermission")
    private void showDevices() {
        var adapter = getSystemService(BluetoothManager.class).getAdapter();
        List<BluetoothDevice> devices = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        if (adapter != null && adapter.isEnabled()) {
            for (BluetoothDevice d : adapter.getBondedDevices()) {
                devices.add(d);
                labels.add(name(d) + "\n" + d.getAddress());
            }
            empty.setText(R.string.no_devices);
        } else {
            empty.setText(R.string.bluetooth_off_list);
        }
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, labels));
        list.setOnItemClickListener((parent, view, pos, id) -> pin(devices.get(pos)));
    }

    // Aufruf nur nach geprüfter BLUETOOTH_CONNECT-Berechtigung (onResume/onRequestPermissionsResult).
    @SuppressLint("MissingPermission")
    private static String name(BluetoothDevice d) {
        String alias = d.getAlias();
        return alias != null ? alias : d.getAddress();
    }

    private void pin(BluetoothDevice device) {
        ShortcutManager sm = getSystemService(ShortcutManager.class);
        if (!sm.isRequestPinShortcutSupported()) {
            Toast.makeText(this, R.string.pin_unsupported, Toast.LENGTH_LONG).show();
            return;
        }
        String address = device.getAddress();
        Intent launch = new Intent(this, OpenDetailsActivity.class)
                .setAction(Intent.ACTION_VIEW)
                .putExtra(DetailsLink.EXTRA_ADDRESS, address);
        ShortcutInfo info = new ShortcutInfo.Builder(this, DetailsLink.shortcutId(address))
                .setShortLabel(name(device))
                .setLongLabel(name(device))
                .setIcon(Icon.createWithResource(this, R.drawable.ic_launcher))
                .setIntent(launch)
                .build();
        sm.requestPinShortcut(info, null);
    }
}
