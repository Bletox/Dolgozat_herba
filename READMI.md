# Herba növénylekérdező

JavaFX asztali alkalmazás, amely egy REST API szerverről lekérdezi a növényeket, és táblázatban jeleníti meg őket.

## Feladat

Feladat 008: kapcsolódás a `herba_express_api` backend szerverhez, a növények (`id`, `name`) lekérdezése és megjelenítése.

## Funkciók

- Növények lekérdezése a REST API-ból és megjelenítése táblázatban (`id`, `name`)
- Névjegy gomb, amely névjegy párbeszédablakot jelenít meg
- Kilépés gomb
- Hibakezelés: ha a szerver nem érhető el, hibaüzenet jelenik meg

## Szerkezet

| Fájl | Szerep |
| --- | --- |
| `App.java` | Az alkalmazás indítása |
| `MainController.java` | A felület vezérlése (táblázat, gombok) |
| `Plant.java` | A növény adatmodellje (`id`, `name`) |
| `PlantFetcher.java` | Interfész, amely kötelezővé teszi a lekérő metódust (`getPlants`) |
| `RestPlantFetcher.java` | Az adatlekérést végző osztály, megvalósítja az interfészt |
| `module-info.java` | A Java modul leírója |
| `mainScene.fxml` | A felület leírása |

## Követelmények

- JDK 11 vagy újabb
- Maven
- Node.js és npm a REST API szerverhez
- A [herba_express_api](https://github.com/oktat/herba_express_api) szerver

## Futtatás

1. A REST API szerver indítása:

```bash
cd herba_express_api
npm install
node op key:generate
npm run dev
```

   A szerver a `http://localhost:8000` címen fut.

2. Az alkalmazás indítása a projekt mappájában:

```bash
mvn clean javafx:run
```

## Szerző

Lengyel István, Szoft II/N

GitHub: [Bletox](https://github.com/Bletox/)

## Licenc

MIT