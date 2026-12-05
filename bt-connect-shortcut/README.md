[Zur deutschen Version](#deutsch)

# bt-connect-shortcut

Android app that puts one home screen icon per paired Bluetooth device. Tapping the icon opens the device details page in the system settings; tap "Connect" there once. No background service, no status display.

## Why it does not connect directly

Since Android 13, `BluetoothA2dp.connect()` requires the `BLUETOOTH_PRIVILEGED` permission, which only system apps get. The app therefore jumps to the exported settings activity `com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS` (extra `device_address`, protected by `BLUETOOTH_CONNECT`). If that fails, it opens the general Bluetooth settings.

## Build

Requirements: JDK 17+ (`JAVA_HOME`), Android SDK (`ANDROID_HOME`) with `platforms;android-37.0`.

```
./gradlew test lint assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Releases and installation

Signed APKs are attached to the [GitHub releases](https://github.com/the3ver/Android-tools/releases) (tags `bt-connect-shortcut-v<X.Y.Z>`). Download `bt-connect-shortcut-<version>.apk` on the phone and install it (allow installing from unknown sources once), or use `adb install -r bt-connect-shortcut-<version>.apk`.

To publish a release: raise `versionName` and `versionCode` in `app/build.gradle.kts`, commit, then push a matching tag:

```
git tag bt-connect-shortcut-v0.1.2
git push origin bt-connect-shortcut-v0.1.2
```

The workflow `.github/workflows/release-bt-connect-shortcut.yml` aborts if the tag does not match `versionName`. It signs with the repository secrets `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD` and `ANDROID_KEY_PASSWORD`. Locally, `assembleRelease` signs only when `ANDROID_KEYSTORE_PATH`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS` and `ANDROID_KEY_PASSWORD` are set; otherwise it produces an unsigned APK.

## Structure

- `DetailsLink`: pure logic (address check, decision), JUnit tests in `app/src/test`.
- `MainActivity`: list of paired devices; a tap pins an icon via `requestPinShortcut`.
- `OpenDetailsActivity`: invisible trampoline behind the icon, opens the details page and finishes.

---

## Deutsch

Android-App, die pro gekoppeltem Bluetooth-Gerät ein Icon auf den Homescreen legt. Ein Tipp aufs Icon öffnet die Gerätedetails-Seite der System-Einstellungen, dort einmal auf "Verbinden" tippen. Kein Hintergrunddienst, keine Statusanzeige.

### Warum kein Direkt-Verbinden

Seit Android 13 verlangt `BluetoothA2dp.connect()` die Berechtigung `BLUETOOTH_PRIVILEGED`, die nur System-Apps bekommen. Die App springt deshalb auf die exportierte Settings-Activity `com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS` (Extra `device_address`, geschützt durch `BLUETOOTH_CONNECT`). Klappt das nicht, öffnet sie die allgemeinen Bluetooth-Einstellungen.

### Bauen

Voraussetzungen: JDK 17+ (`JAVA_HOME`), Android SDK (`ANDROID_HOME`) mit `platforms;android-37.0`.

```
./gradlew test lint assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Releases und Installation

Signierte APKs hängen an den [GitHub-Releases](https://github.com/the3ver/Android-tools/releases) (Tags `bt-connect-shortcut-v<X.Y.Z>`). `bt-connect-shortcut-<version>.apk` auf dem Handy herunterladen und installieren (Installation aus unbekannten Quellen einmal erlauben) oder `adb install -r bt-connect-shortcut-<version>.apk`.

Release veröffentlichen: `versionName` und `versionCode` in `app/build.gradle.kts` erhöhen, committen, dann passenden Tag pushen:

```
git tag bt-connect-shortcut-v0.1.2
git push origin bt-connect-shortcut-v0.1.2
```

Der Workflow `.github/workflows/release-bt-connect-shortcut.yml` bricht ab, wenn der Tag nicht zu `versionName` passt. Er signiert mit den Repository-Secrets `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD` und `ANDROID_KEY_PASSWORD`. Lokal signiert `assembleRelease` nur, wenn `ANDROID_KEYSTORE_PATH`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS` und `ANDROID_KEY_PASSWORD` gesetzt sind, sonst entsteht ein unsigniertes APK.

### Aufbau

- `DetailsLink`: reine Logik (Adressprüfung, Entscheidung), JUnit-Tests in `app/src/test`.
- `MainActivity`: Liste gekoppelter Geräte, Tipp legt per `requestPinShortcut` ein Icon ab.
- `OpenDetailsActivity`: unsichtbares Sprungbrett hinter dem Icon, öffnet die Detailseite und beendet sich.
