# NovaRynek 1.3.0 — Fabric 1.21.4 / Java 21

Lokalna, oznaczona symulacja rynku. `/fr` lub `/rynek` otwierają rynek, H lub `/novaportfel` otwierają portfel. EasyCzek jest niezależny. Prawdziwy `/ah` i scoreboard serwera pozostają bez zmian. Po prawej u góry widoczny jest osobny HUD „NovaRynek DEMO” z lokalnym saldem.

- 280 domyślnych ofert (10 stron). Stara konfiguracja otrzymuje 248 dodatkowych ofert jednorazowo, do limitu 10000; istniejące oferty zachowujemy. Liczba stron zależy od filtrów i konfiguracji.
- Czerwony barwnik w slocie 48 – poprzednia strona, jasnozielony w slocie 50 – następna; nieaktywne na granicach.
- H: wpisz dodatnią kwotę i kliknij + Dodaj (lub Enter). Wydatki nie są zerowane, saldo i budżet rosną. Saldo zapisuje się w config/novarynek-wallet.json.
- `/novaportfel ustaw <kwota>` nadal ustawia budżet i zeruje wydatki. `/fakerynek add <cena>` kopiuje trzymany przedmiot do lokalnej oferty. `/novarynekinfo` sprawdza wersję.

## Budowanie
Rozpakuj ZIP, prześlij cały folder src, pliki Gradle i .github/workflows/main.yml na GitHub. Jeżeli .github nie został przesłany, utwórz workflow ręcznie i wklej zawartość pliku. Actions → Build NovaRynek → najnowszy run → Artifacts → NovaRynek. Rozpakuj pobrany artefakt i wgraj wewnętrzny NovaRynek-1.3.0.jar do mods (usuń poprzednią wersję). Nie usuwaj config. Wymaga Fabric API 1.21.4.

Projekt źródłowy, nie JAR. Pełna kompilacja i test w grze nie zostały wykonane w środowisku autora.
