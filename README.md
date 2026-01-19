# Selenium UI Testing Framework - Matrix Store

Ovaj projekt predstavlja okvir (framework) za automatsko testiranje web stranice Matrix Store koristeći Selenium WebDriver i TestNG.
Web stranica se nalazi na sljedećem linku: https://mbekic.github.io/Matrix/

## Korištene tehnike i alati
 - Apache Maven 
 - Google Chrome 
 - IntelliJ IDEA Community Edition
 - Java 21.0.9
 - Selenium WebDriver
 - TestNG
 - WebDriverManager

## Napredne tehnike
 - .gitignore – ignoriranje build i IDE datoteka
 - Cross-browser spremnost (Chrome / Firefox)
 - Explicit waits (WebDriverWait) – čekanje elemenata bez Thread.sleep
 - OOP pristup – BaseTest, BasePage, DriverFactory
 - Page Object Model (POM) – odvajanje logike testova od strukture stranica
 - WebDriverManager – automatsko upravljanje browser driverima

## Struktura projekta
Projekt je organiziran po Page Object Model obrascu s jasnom podjelom na infrastrukturne klase (core), stranice (pages) te testne slučajeve (tests).

## Testni slučajevi
   1. Provjera navigacijskog izbornika na početnoj stranici
   2. Provjera naslova stranice Košarica
   3. Provjera stranice Korisnički račun i mailto linka
   4. Provjera sadržaja stranice Informacije
   5. Provjera mailto linka na stranici Kontakt
   6. Provjera proizvoda, cijena i gumba u kategoriji Skateboard
   7. Provjera proizvoda, cijena i gumba u kategoriji Pennyboard

## Pokretanje testova
Nakon otvaranja projekta u IntelliJ IDEA testove je moguće pokrenuti na neke od sljedećih načina:
 - Desni klik na MatrixStoreTests -> Run
 - Desni klik na testng.xml -> Run

## Rezultati testiranja
 - Ukupno testova: 7
 - Prošli testovi: 7
 - Neuspjeli testovi: 0

 

