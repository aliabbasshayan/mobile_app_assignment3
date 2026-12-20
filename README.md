# Android Application Suite — Assignment 2, 3 & 4 (Java + XML)

An enhanced Android application featuring complete authentication, local SQLite data integration, custom & default data adapters, options/context/popup menus, tab & drawer navigation, offline storage sync, REST API web services, and an embedded WebView mini-browser built using **Java** and **XML layout resources** in Android Studio.

---

## 📱 Implemented Features & Screens Overview

### Assignment 2 Features
1. **Splash Screen ([SplashActivity.java](app/src/main/java/com/example/myapplication/SplashActivity.java))**
   - Built using **ConstraintLayout**.
   - Displays app logo, title, and loading bar, navigating to Login after 2 seconds.
2. **Login Screen ([MainActivity.java](app/src/main/java/com/example/myapplication/MainActivity.java))**
   - Hardcoded default credentials (`admin` / `password123`) and dynamic user credentials saved in `SharedPreferences`.
   - Includes inputs for username/email and password, reset button, and navigation links.
3. **Registration Screen ([RegisterActivity.java](app/src/main/java/com/example/myapplication/RegisterActivity.java))**
   - Full Name, Email, Password, and Confirm Password with complete regex and validation.
4. **Forgot & Reset Password Screens ([ForgotPasswordActivity.java](app/src/main/java/com/example/myapplication/ForgotPasswordActivity.java) & [ResetPasswordActivity.java](app/src/main/java/com/example/myapplication/ResetPasswordActivity.java))**
   - Account recovery and password update flow.
5. **Dashboard Screen ([LandingActivity.java](app/src/main/java/com/example/myapplication/LandingActivity.java))**
   - **GridLayout** displaying module cards (Courses, Tab View, Navigation Drawer, Web Services, Mini Browser, Profile).
6. **Profile / Settings Screen ([ProfileActivity.java](app/src/main/java/com/example/myapplication/ProfileActivity.java))**
   - Displays user details and technical skills grid with logout functionality.

---

### 🚀 Assignment 3 Features

1. **SQLite Database Integration ([DatabaseHelper.java](app/src/main/java/com/example/myapplication/DatabaseHelper.java))**
   - SQLite OpenHelper managing an internal `courses` table.
   - Pre-seeded initial data on creation with full CRUD support (Insert, Read, Update, Delete).

2. **Custom & Default Adapters ([CourseAdapter.java](app/src/main/java/com/example/myapplication/CourseAdapter.java) & [NewsFragment.java](app/src/main/java/com/example/myapplication/NewsFragment.java))**
   - **Custom Adapter (`CourseAdapter`):** Binds SQLite `CourseItem` objects to a `RecyclerView` card layout ([item_course.xml](app/src/main/res/layout/item_course.xml)).
   - **Default Adapter (`ArrayAdapter`):** Binds academic announcements list to a `ListView` inside `NewsFragment`.

3. **Complete Menu Implementations**
   - **Options Menu ([menu_options.xml](app/src/main/res/menu/menu_options.xml)):** App-level options (Add Course, Refresh Data, Tab View, Drawer View, About, Logout).
   - **Context Menu:** Long-pressing any course card opens a context menu with options (*View Details*, *Edit Course*, *Delete Course*).
   - **Popup Menu ([menu_popup.xml](app/src/main/res/menu/menu_popup.xml)):** Tapping the 3-dot overflow button on any course card anchors a popup menu with item options (*View Details*, *Edit Course*, *Delete Course*).

4. **Navigation Components**
   - **Navigation Drawer ([DrawerActivity.java](app/src/main/java/com/example/myapplication/DrawerActivity.java)):** `DrawerLayout` with side `NavigationView` ([menu_drawer.xml](app/src/main/res/menu/menu_drawer.xml)) and custom header view ([nav_header.xml](app/src/main/res/layout/nav_header.xml)).
   - **Tab Navigation ([TabNavigationActivity.java](app/src/main/java/com/example/myapplication/TabNavigationActivity.java)):** `TabLayout` integrated with `ViewPager2` and `FragmentStateAdapter` ([TabPagerAdapter.java](app/src/main/java/com/example/myapplication/TabPagerAdapter.java)).

---

### 🌐 Assignment 4 Features (Newly Implemented)

1. **Offline Support & Storage Sync ([OfflineSyncManager.java](app/src/main/java/com/example/myapplication/OfflineSyncManager.java))**
   - Internal storage manager integrating **SharedPreferences** (last sync timestamp, sync preferences, network connectivity) and **SQLite** database.
   - Automatic offline fallback serving cached SQLite data when device is disconnected.

2. **Web Services & REST API Integration ([WebServiceActivity.java](app/src/main/java/com/example/myapplication/WebServiceActivity.java))**
   - Background HTTP API connection querying public REST endpoint (`https://jsonplaceholder.typicode.com/posts`).
   - Supports **GET** (fetch & parse JSON posts into a RecyclerView via `ApiPostAdapter.java`) and **POST** (submit new data payload to remote API).
   - Live network status monitoring (Online / Offline mode).

3. **Embedded Mini Browser Module ([WebViewActivity.java](app/src/main/java/com/example/myapplication/WebViewActivity.java))**
   - Built-in `WebView` module with custom `WebViewClient` and `WebChromeClient`.
   - URL address bar, horizontal loading progress bar, back/forward/refresh navigation controls.
   - Quick Bookmark shortcuts (Google, Wikipedia, GitHub, Android Docs).

---

## ⚙️ Technical Requirements Checklist

- [x] **Single Application Base:** Extended the existing Java + XML project across Assignments 2, 3, and 4.
- [x] **Data Source & Offline Support:** SQLite Database (`AppDatabase.db`) + `SharedPreferences` for offline caching and sync tracking.
- [x] **Web Services:** REST API integration supporting GET & POST HTTP requests with JSON parsing.
- [x] **WebView Module:** Custom mini browser inside the app supporting web navigation and quick bookmarks.
- [x] **Adapters:** Custom `CourseAdapter` and `ApiPostAdapter` for RecyclerView, default `ArrayAdapter` for ListView.
- [x] **Menus:** Options Menu, Context Menu, and Popup Menu.
- [x] **Navigation:** Both Tab Navigation (`TabLayout` + `ViewPager2`) and Navigation Drawer (`DrawerLayout` + `NavigationView`).

---

## 🗺️ Navigation Flow

```
[Splash Screen]
      │
      ▼ (auto 2s delay)
[Login Screen] ───────┬──────────────────────────┐
      │               │                          │
      │ (Login)       │ (Register)               │ (Forgot Pwd)
      ▼               ▼                          ▼
[Dashboard]    [Register Screen]        [Forgot Password]
   ├──► [Navigation Drawer]                      │
   │       ├── Course Catalog (SQLite)           ▼
   │       ├── Tab View (ViewPager2) ◄── [Reset Password]
   │       ├── Web Services & REST API Sync
   │       └── Mini Browser (WebView)
   │
   ├──► [Web Services Screen] ──► REST API (GET / POST JSON)
   │
   ├──► [Mini Browser Screen] ──► Embedded WebView Module
   │
   └──► [Tab Navigation]
           ├── Tab 1: Course Catalog (RecyclerView + SQLite + Menus)
           ├── Tab 2: Academic News (ListView + ArrayAdapter)
           └── Tab 3: Quick Settings (Night Mode Toggle)
```

---

## 🛠️ Project Setup

1. Open the project folder in **Android Studio**.
2. Sync Gradle files (`compileSdk 36`, `minSdk 24`, `Java 11`).
3. Run the application on an emulator or physical device.
