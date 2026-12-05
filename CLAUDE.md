# android-tools

- Jedes Tool ist ein eigenes Gradle-Projekt im eigenen Unterordner. Bauen und testen im Tool-Ordner: `./gradlew test lint assembleDebug`.
- SDK aus `ANDROID_HOME` (Windows-PC: `~/Android/Sdk`, Linux-Container: `~/.local/android-sdk`), JDK aus `JAVA_HOME`. Fehlt `ANDROID_HOME`, scheitert der Build mit "SDK location not found".
- Doku (READMEs usw.) zweisprachig: Englisch zuerst, ganz oben der Link `[Zur deutschen Version](#deutsch)`, nach einem `---` die deutsche Fassung unter `## Deutsch`. Neues Tool in die Tabelle beider Sprachen der Haupt-README eintragen.
- Repo ist öffentlich: keine echten Geräteadressen, Namen oder andere private Daten in Code, Tests oder Doku.
