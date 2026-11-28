# Ganpati Darshan 🙏

An Android app for exploring Mumbai's most famous Ganpati pandals. Browse a grid of Ganpati images, tap one to read about it, and open its location on a map.

## Features

- **Image grid**: Ganpati idols shown in a two-column `RecyclerView`, with images loaded from the web using Glide
- **Detail screen**: tap any Ganpati to see its description and location link
- **Map view**: a "View Ganpatis on Map" button opens a Google My Maps embed inside the app, so you can see all the pandals in one place
- **Pandals included**:
  - Lalbaugcha Raja
  - Ganesh Galli (Mumbaicha Raja)
  - Andhericha Raja
  - Chinchpoklicha Chintamani
  - Khetwadicha Ganraj
  - GSB Seva Mandal Ganpati (King's Circle)

## Screenshots

<!-- Add screenshots here, e.g. docs/home.png, docs/detail.png, docs/map.png -->

| Home | Detail | Map |
|------|--------|-----|
| _coming soon_ | _coming soon_ | _coming soon_ |

## Tech stack

- **Language:** Java
- **Platform:** Android (AndroidX, `AppCompatActivity`)
- **UI:** `RecyclerView` with `GridLayoutManager`, View Binding
- **Images:** [Glide](https://github.com/bumptech/glide)
- **Map:** Google My Maps embedded in a `WebView`

## Project structure

```
app/src/main/java/com/example/ganpatidarshan/
├── MainActivity.java     # Home screen: Ganpati grid + map button
├── DetailActivity.java   # Details for the selected Ganpati
├── MapActivity.java      # WebView showing the Google My Maps embed
├── GanpatiAdapter.java   # RecyclerView adapter
└── model/
    └── GanpatiItem.java  # Data model (name, image URL, description, map link)
```

## Getting started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (latest stable recommended)
- An Android device or emulator
- An internet connection (images and the map are loaded online)

### Run the app

1. Clone the repository:
   ```bash
   git clone https://github.com/nd0097/GanpatiDarshan.git
   ```
2. Open the project in Android Studio.
3. Let Gradle sync finish.
4. Select a device or emulator and click **Run** ▶.

## Permissions

The app requests:

- `INTERNET`: to load images and the map
- `ACCESS_NETWORK_STATE`: used by Glide to handle network changes

## Adding a new Ganpati

Open `MainActivity.java` and add an entry in `buildData()`:

```java
list.add(new GanpatiItem(
        "Name of the Ganpati",
        "https://link-to-image.jpg",
        "Short description.",
        "https://maps.app.goo.gl/your-location-link"
));
```

## Roadmap

- [ ] Bundle images locally so the app works offline
- [ ] Search and filter the list
- [ ] Add more pandals across Mumbai
