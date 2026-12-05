# bt-connect-shortcut

Android-App, die pro gekoppeltem Bluetooth-Gerät ein Icon auf den Homescreen legt. Ein Tipp aufs Icon öffnet die Gerätedetails-Seite der System-Einstellungen, dort einmal auf "Verbinden" tippen. Kein Hintergrunddienst, keine Statusanzeige.

## Warum kein Direkt-Verbinden

Seit Android 13 verlangt `BluetoothA2dp.connect()` die Berechtigung `BLUETOOTH_PRIVILEGED`, die nur System-Apps bekommen. Die App springt deshalb auf die exportierte Settings-Activity `com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS` (Extra `device_address`, geschützt durch `BLUETOOTH_CONNECT`). Klappt das nicht, öffnet sie die allgemeinen Bluetooth-Einstellungen.

## Bauen

Voraussetzungen: JDK 17+ (`JAVA_HOME`), Android SDK (`ANDROID_HOME`) mit `platforms;android-37.0`.

```
./gradlew test lint assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Aufbau

- `DetailsLink`: reine Logik (Adressprüfung, Entscheidung), JUnit-Tests in `app/src/test`.
- `MainActivity`: Liste gekoppelter Geräte, Tipp legt per `requestPinShortcut` ein Icon ab.
- `OpenDetailsActivity`: unsichtbares Sprungbrett hinter dem Icon, öffnet die Detailseite und beendet sich.
