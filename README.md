# Sign Swap Fix

Mod kliencki Fabric dla Minecraft Java 1.21.4.

Podczas edycji zwykłej lub wiszącej tabliczki przypisany klawisz **Zamień przedmioty w rękach** (domyślnie F) wykonuje natywną akcję Minecrafta zamiany głównej i drugiej ręki. Znak przypisany do tego klawisza nie jest wpisywany w tekst tabliczki.

## Funkcje
- Odbiera naciśnięcie z kolejki KeyBinding w głównej obsłudze klawiszy klienta.
- Wykonuje natywną akcję `SWAP_ITEM_WITH_OFFHAND`.
- Blokuje wpisanie klawisza zmiany ręki do tekstu.
- Respektuje przypisanie klawisza w ustawieniach Minecrafta.
- Działa po stronie klienta; serwer nie wymaga instalacji moda.

## Wymagania
- Minecraft Java 1.21.4
- Fabric Loader 0.16.9 lub nowszy
- Java 21

Fabric API nie jest wymagana.

## Budowanie

```sh
gradle build
```

Gotowy plik JAR pojawi się w `build/libs/signswapfix-1.0.5.jar`.

Na Windows można użyć `build.bat`, a na Linux/macOS `./build.sh`.

## Instalacja
Skopiuj `signswapfix-1.0.5.jar` do folderu `.minecraft/mods` i uruchom profil Fabric dla Minecrafta 1.21.4.
