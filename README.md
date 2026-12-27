# Sign Swap Fix

Mod kliencki Fabric dla Minecraft Java 1.21.4.

Gdy otwarta jest edycja zwykłej lub wiszącej tabliczki, przypisany w ustawieniach klawisz **Zamień przedmioty w rękach** (domyślnie F) wykonuje natywną akcję Minecrafta zamiany ręki głównej z drugą ręką. Naciśnięcie klawisza oraz odpowiadający mu znak są przechwytywane na poziomie globalnego wejścia klawiatury, więc edytor tabliczki pozostaje otwarty.

## Funkcje
- Zamienia przedmiot w ręce głównej z przedmiotem w drugiej ręce.
- Nie wpisuje F do tekstu tabliczki.
- Respektuje przypisanie klawisza w ustawieniach Minecrafta.
- Wykonuje zamianę raz na fizyczne naciśnięcie.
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

Gotowy plik JAR pojawi się w `build/libs/signswapfix-1.0.6.jar`.

Na Windows można użyć `build.bat`, a na Linux/macOS `./build.sh`.

## Instalacja
Usuń starszą wersję Sign Swap Fix z folderu `.minecraft/mods`, skopiuj tam `signswapfix-1.0.6.jar` i uruchom profil Fabric dla Minecrafta 1.21.4.
