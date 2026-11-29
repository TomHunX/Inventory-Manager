# RAKTÁRKEZELŐ ALKALMAZÁS

A programot elsősorban a strukturált tervezés gyakorlására készítettem

## Funkciók
- Termékek hozzáadása és törlése
- Termékek mennyiségének növelése és eladása
- Termékek kilistázása névvel és összértékkel 
- Keresés vonalkód alapján
- Hibakezelések: szám helyett betű, nem számjegyekből áll a vonalkód, negatív ár vagy mennyiség, több eladandó termék, mint amennyi a raktáron van, nem található termék, duplikált termék

## Felépítés
- Product - A termék adatai és szabályai
- Inventory - Raktárkezelés műveletei
- ConsoleMenu - Konzolos menü, ez kommunikál a felhasználóval
- Kivételkezelések - Saját kivételek

## Hogyan futtasd
Java 21 vagy újabb kell hozzá, és pl.: IntelliJ-ben a Main.java futtatásával

## Tervek

- Tesztek
- Mentés fájlba, továbbá fájl beolvasás