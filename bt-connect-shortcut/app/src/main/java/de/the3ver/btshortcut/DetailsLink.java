package de.the3ver.btshortcut;

import java.util.regex.Pattern;

/** Reine Logik ohne Android-Abhängigkeiten, damit sie per JUnit testbar ist. */
final class DetailsLink {

    /** Exportierte Activity der System-Einstellungen, geschützt durch BLUETOOTH_CONNECT. */
    static final String SETTINGS_ACTION = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    static final String SETTINGS_EXTRA_ADDRESS = "device_address";
    /** Fragment-Argumente, falls die Settings-Activity das Extra nicht direkt liest. */
    static final String SETTINGS_EXTRA_FRAGMENT_ARGS = ":settings:show_fragment_args";

    static final String EXTRA_ADDRESS = "de.the3ver.btshortcut.ADDRESS";

    enum Outcome { OPEN_DETAILS, INVALID_ADDRESS, NO_PERMISSION, BLUETOOTH_OFF, NOT_PAIRED }

    private static final Pattern ADDRESS = Pattern.compile("([0-9A-F]{2}:){5}[0-9A-F]{2}");

    private DetailsLink() {
    }

    static boolean isValidAddress(String address) {
        return address != null && ADDRESS.matcher(address).matches();
    }

    static String shortcutId(String address) {
        return "bt-" + address;
    }

    /** Reihenfolge: ohne gültige Adresse und Berechtigung lässt sich der Rest nicht prüfen. */
    static Outcome decide(String address, boolean permissionGranted, boolean bluetoothOn, boolean paired) {
        if (!isValidAddress(address)) return Outcome.INVALID_ADDRESS;
        if (!permissionGranted) return Outcome.NO_PERMISSION;
        if (!bluetoothOn) return Outcome.BLUETOOTH_OFF;
        if (!paired) return Outcome.NOT_PAIRED;
        return Outcome.OPEN_DETAILS;
    }
}
