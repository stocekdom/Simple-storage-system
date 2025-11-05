# BI-TJV Semestral

## Dotaz navic
- Zobrazení objednávek pro produkt, který je dražší než zadaný parametr

## Klient business operace
- Upravý cenu produktů, které jsou v zadané kategorii, pokud produkt nebyl v posledním měsíci změněn

## Spušťení
- Z hlavního adresáře: 
- 1) Databáze: docker-compose up -d
- PS: bohužel mi nešel zprovoznit docker aby se zpoustel klient i server v kontejnerech takže se musí otevřít dva terminály a zpustit klienta a server ručně :-(
- 2) Server : 
- a) Linux: ./serverSide/SupermarketSystem/gradlew -p ./serverSide/SupermarketSystem bootRun
- b) Windows: .\serverSide\SupermarketSystem\gradlew.bat -p .\serverSide\SupermarketSystem bootRun
- 3) Klient
- a) Linux: ./clientSide/SupermarketSystemClient/gradlew -p ./clientSide/SupermarketSystemClient bootRun
- b) Windows: \clientSide\SupermarketSystemClient\gradlew.bat -p .\clientSide\SupermarketSystemClient bootRun   
- PS: Zakladní data jsou v /serverSide ale fungují pokud už je databáze inicializovaná a pokud je soubor data.sql v main/resources tak ho používají i testy a nefungují :-(
