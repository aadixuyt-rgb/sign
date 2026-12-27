# Sign Swap Fix

Mod kliencki Fabric dla Minecraft Java 1.21.4. Wersja 1.0.3 poprawia parametry SlotActionType.SWAP: zamienia wybrany slot paska (36–44) z offhand (slot 40).nięcie slotu offhand i wybranego slotu paska szybkiego dostępu: zamiana ekwipunku jest wysyłana bezpośrednio przy naciśnięciu i nie powtarza się przy przytrzymaniu. Pozwala używać przypisanego klawisza „Zamień przedmioty w rękach” (domyślnie F) podczas edycji zwykłej lub wiszącej tabliczki.

## Funkcje
- Wykonuje zamianę przedmiotu z głównej ręki z przedmiotem w drugiej ręce.
- Nie wpisuje litery F (ani znaku przypisanego do zmienionego klawisza) do tekstu tabliczki.
- Respektuje przypisanie klawisza w ustawieniach Minecrafta.
- Działa po stronie klienta; serwer nie wymaga instalacji moda.

## Wymagania
- Minecraft Java 1.21.4
- Fabric Loader 0.16.9 lub nowszy
- Java 21
- Gradle 8.11.1 (do budowania projektu)

Fabric API nie jest wymagana.

## Budowanie
W katalogu repozytorium uruchom:

```sh
gradle build
```

Gotowy plik JAR pojawi się w `build/libs/signswapfix-1.0.3.jar`.

Na Windows można użyć `build.bat`, a na Linux/macOS `./build.sh`.

## Instalacja
Skopiuj `signswapfix-1.0.3.jar` do folderu `.minecraft/mods` i uruchom profil Fabric dla Minecrafta 1.21.4.
