# Food Delivery demo app
A CRUD Android application prototype for food delivery. Features item searching, browsing and ordering mockup. Built on Jetpack Compose framework using PostgreSQL for item storage.

<img src="Preview.png" alt="Preview" style="width:50%; height:auto;">

## Project structure
```
├── app/			-- Subproject directory
│   ├── build.gradle.kts			-- Subproject-level build file
│   └── src/			-- Subproject source files
│       ├── main/
│       │   ├── AndroidManifest.xml			-- Android application metadata
│       │   ├── keepRules/
│       │   ├── kotlin/			-- Kotlin source code
│       │   ├── res/			-- Android resource files (.xml, .webp, ...)
│       │   └── resources/			-- JSON config files (physically cannot put them in /res for some reason)
│       └── test/			-- Unit tests
├── build.gradle.kts			-- Root build file with dependecnies
├── gradle/			-- Gradle executable and configs
├── gradle.properties			-- Gradle execution configuration
├── gradlew			-- Gradle wrapper (Windows)
├── gradlew.bat			-- Gradle wrapper (linux, Mac)
├── postgresql/			-- Sql scripts for database reproduction
├── Preview.png
├── README.md
└── settings.gradle.kts			-- Global build settings
```
Android Studio build structure documentation can be found [here](https://developer.android.com/build/android-build-structure)

## Building
Recommended setup:
* Android Studio IDE
* Gradle build system (comes with Android Studio)

Import the project into Android Studio. Synchronize Gradle scripts to automatically setup all dependencies. Export an APK file or run the application right away.

## PostgreSQL database
The prototype connects directly to the Postgres database (db connection secrets aren't safe!!!) using a config file from: `app/src/main/resources/dbconfig.json`. A config must be made manually using the following template:
```
{
  "DB_HOST": "<host address>",
  "DB_PORT": "<port>",
  "DB_NAME": "<database name>",
  "USR_NAME": "<user name>",
  "USR_PASS": "<user password>"
}
```
## A complete config file for the hosted database can be found in the Google Drive folder for documentation.

Alternatively, a database can be setup manually using scripts in the `postgres/` folder.
