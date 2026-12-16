# Food Delivery demo app
A CRUD Android application prototype for food delivery. Features item searching, browsing and ordering mockup. Built on Jetpack Compose framework using PostgreSQL for item storage.

<img src="Preview.png" alt="Preview" style="width:50%; height:auto;">

---
# Progress
- [x] PPS
- [ ] PPA (4.1 must be rewritten)
- [ ] PKV (minor tweaks)
- [ ] TST (nothing)
- [x] SDK
- [ ] Prototype (missing 2-3 screens and some minor improvements)
---

## Project structure
```
├── app/															-- Subproject directory
│   ├── build.gradle.kts							-- Subproject-level build file
│   └── src/													-- Subproject source files
│       ├── main/
│       │   ├── AndroidManifest.xml		-- Android application metadata
│       │   ├── keepRules/
│       │   ├── kotlin/								-- Kotlin source code
│       │   ├── res/									-- Android resource files (.xml, .webp, ...)
│       │   └── resources/ 						-- JSON config files (physically cannot put them in /res for some reason)
│       └── test/ 										-- Unit tests
├── build.gradle.kts									-- Root build file with dependecnies
├── gradle/														-- Gradle executable and configs
├── gradle.properties									-- Gradle execution configuration
├── gradlew														-- Gradle wrapper (Windows)
├── gradlew.bat												-- Gradle wrapper (linux, Mac)
├── postgresql/												-- Sql scripts for database reproduction
├── Preview.png
├── README.md
└── settings.gradle.kts								-- Global build settings
```
Android Studio build structure documentation can be found [here](https://developer.android.com/build/android-build-structure)

## Building
Minimal setup (in theory):
* Gradle build system

Recommended setup:
* Android Studio IDE
* Gradle build system (comes with Android Studio)

## PostgreSQL database
The application connects to the Postgres database using a config file from: `app/src/main/resources/dbconfig.json`. A config must be made manually using the following template:
```
{
  "DB_HOST": "<host address>",
  "DB_PORT": "<port>",
  "DB_NAME": "<database name>",
  "USR_NAME": "<user name>",
  "USR_PASS": "<user password>"
}
```
PostgreSQL connection can be tested using a unit test found at `app/src/test/kotlin/com.example.doordashtwo`.

> [!NOTE]
> If connection fails, the application uses placeholder data instead. Edit `example_*.json` files at `app/src/main/resources/` to change placeholder items.

## A complete config file to the hosted database can be found in the Google Drive folder for documentation.

Steps for manual database reproduction can be found in `/postgres folder.`

> [!WARNING]
> In-app database connection under `localhost` (using `adb reverse` command) and `10.0.2.2` have not been tested.
