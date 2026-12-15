# Food Delivery demo app
A food delivery prototype that features item searching, browsing, ordering and a menu. Built on Jetpack Compose framework using PostgreSQL for item storage.

<img src="Preview.png" alt="Preview" style="width:50%; height:auto;">

---
# !!READ!!
Since the prototype and documentation isn't finished, we will be working on it up until **Decemeber 21th**. In the meanwhile, you can start preparing the environment and read already finished documents.
- [x] PPS (it does miss 2.2 usecase something something, but thats not a huge deal)
- [ ] PPA (4.1 must be rewritten)
- [ ] PKV
- [ ] TST (._.xd)
- [x] SDK
- [ ] Prototype (missing 2-3 screens and some minor improvements)
---

## Building
Minimal setup (in theory):
* Gradle build system

Recommended setup:
* Android Studio IDE
* Gradle build system (comes with Android Studio)

## PostgreSQL database
The source code does not come with a database. One must be setup using `*.sql` files found in `/postgress` folder.
> [!NOTE]
> A database is NOT required to run the application. Edit `example_*.json` files at `app/src/main/resources/` to change placeholder items.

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
> [!WARNING]
> In-app database connection under `localhost` (using `adb reverse` command) and `10.0.2.2` are unsupported and likely result in a very helpful exception: `Something unusual has occured to cause the driver to fail. Please report this exception.`
