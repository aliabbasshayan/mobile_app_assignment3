# Android Application Suite — Assignment 2 & 3 (Java + XML)

An enhanced Android application featuring complete authentication, local SQLite data integration, custom & default data adapters, options/context/popup menus, and tab & drawer navigation built using **Java** and **XML layout resources** in Android Studio.

---

## 📱 Implemented Features & Screens Overview

### Assignment 2 Features
1. **Splash Screen ([SplashActivity.java](app/src/main/java/com/example/myapplication/SplashActivity.java))**
   - Built using **ConstraintLayout**.
   - Displays app logo, title, and loading bar, navigating to Login after 2 seconds.
2. **Login Screen ([MainActivity.java](app/src/main/java/com/example/myapplication/MainActivity.java))**
   - Hardcoded default credentials (`admin` / `password123`) and dynamic user credentials.
   - Includes inputs for username/email and password, reset button, and navigation links.
3. **Registration Screen ([RegisterActivity.java](app/src/main/java/com/example/myapplication/RegisterActivity.java))**
   - Full Name, Email, Password, and Confirm Password with complete regex and validation.
4. **Forgot & Reset Password Screens ([ForgotPasswordActivity.java](app/src/main/java/com/example/myapplication/ForgotPasswordActivity.java) & [ResetPasswordActivity.java](app/src/main/java/com/example/myapplication/ResetPasswordActivity.java))**
   - Account recovery and password update flow.
5. **Dashboard Screen ([LandingActivity.java](app/src/main/java/com/example/myapplication/LandingActivity.java))**
   - **GridLayout** displaying module cards (Courses, Tab View, Navigation Drawer, Profile, Analytics, Support).
6. **Profile / Settings Screen ([ProfileActivity.java](app/src/main/java/com/example/myapplication/ProfileActivity.java))**
   - Displays user details and technical skills grid with logout functionality.

---

### 🚀 Assignment 3 Features (Newly Implemented)

1. **SQLite Database Integration ([DatabaseHelper.java](app/src/main/java/com/example/myapplication/DatabaseHelper.java))**
   - SQLite OpenHelper managing an internal `courses` table.
   - Pre-seeded initial data on creation.
   - Full CRUD support: Insert, Read, Update, and Delete courses dynamically.

2. **Custom & Default Adapters ([CourseAdapter.java](app/src/main/java/com/example/myapplication/CourseAdapter.java) & [NewsFragment.java](app/src/main/java/com/example/myapplication/NewsFragment.java))**
   - **Custom Adapter (`CourseAdapter`):** Binds SQLite `CourseItem` objects to a `RecyclerView` card layout ([item_course.xml](app/src/main/res/layout/item_course.xml)).
   - **Default Adapter (`ArrayAdapter`):** Binds academic announcements list to a `ListView` inside `NewsFragment`.

3. **Complete Menu Implementations**
   - **Options Menu ([menu_options.xml](app/src/main/res/menu/menu_options.xml)):** App-level options (Add Course, Refresh Data, Tab View, Drawer View, About, Logout).
   - **Context Menu:** Long-pressing any course card opens a context menu with options (*View Details*, *Edit Course*, *Delete Course*).
   - **Popup Menu ([menu_popup.xml](app/src/main/res/menu/menu_popup.xml)):** Tapping the 3-dot overflow button on any course card anchors a popup menu with item options (*View Details*, *Edit Course*, *Delete Course*).

4. **Navigation Components**
   - **Navigation Drawer ([DrawerActivity.java](app/src/main/java/com/example/myapplication/DrawerActivity.java)):** `DrawerLayout` with side `NavigationView` ([menu_drawer.xml](app/src/main/res/menu/menu_drawer.xml)) and custom header view ([nav_header.xml](app/src/main/res/layout/nav_header.xml)).
   - **Tab Navigation ([TabNavigationActivity.java](app/src/main/java/com/example/myapplication/TabNavigationActivity.java)):** `TabLayout` integrated with `ViewPager2` and `FragmentStateAdapter` ([TabPagerAdapter.java](app/src/main/java/com/example/myapplication/TabPagerAdapter.java)) switching between:
     - 📚 **Courses Tab:** Course Catalog (SQLite + RecyclerView + Menus)
     - 📢 **News Tab:** Academic Announcements (ListView + Default Adapter)
     - ⚙️ **Settings Tab:** App Preferences & System Info

---

## ⚙️ Mandatory Technical Requirements Checklist

- [x] **Same Application Base:** Continued development on the existing Java + XML project.
- [x] **Data Source Integration:** Internal SQLite database (`AppDatabase.db`) with pre-seeded data and full CRUD.
- [x] **Adapters:** Custom `CourseAdapter` for RecyclerView and default `ArrayAdapter` for ListView.
- [x] **Menus:** Options Menu, Context Menu (on long click), and Popup Menu (on overflow button tap).
- [x] **Navigation Components:** Both `TabLayout` + `ViewPager2` Tab Navigation and `DrawerLayout` + `NavigationView` Navigation Drawer.
- [x] **User Interface & Layouts:** `ConstraintLayout`, `LinearLayout`, and `GridLayout` layouts with consistent theme and night-mode support (`values-night/colors.xml`).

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
   │       └── Profile & Settings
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
