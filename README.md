# 💸 MoneyMate — Expense Tracker

MoneyMate is an Android app for tracking personal expenses.
Users can add, edit and delete purchases, see spending by category, check exchange rates,
export and import expenses as CSV files and get a daily reminder. All data is saved on the device.

## 👥 Team and contributions
| Name | Week 12 | Week 13 | Week 14 |
|---|---|---|---|
| Kursakpaev Arkhat | Project setup, data layer, navigation | Room database (Entity, DAO, Database, Repository) | CSV export (File Storage) |
| Marat Nuray | Dashboard and Details screens | Exchange rates screen (Retrofit, Coil) | CSV import (File Storage) |
| Zhanibek Zholdaspek | Add Expense and History screens | Editing expenses and dark theme (DataStore) | Daily reminder (WorkManager), README |

## ✨ Main features
- Dashboard with total expenses and a donut chart by category
- Add, edit and delete expenses (full CRUD with Room)
- History grouped by day with a category filter
- Exchange rates to tenge (KZT) from a REST API with country flags
- Dark / light theme saved with DataStore
- Export all expenses to a CSV file and import expenses from CSV
- Daily reminder notification with WorkManager
- All data and settings are kept after the app is closed

## 📸 Screenshots
| Dashboard | Add Expense | History | Details |
|---|---|---|---|
| ![Dashboard](screenshots/dashboard.png) | ![Add Expense](screenshots/add_expense.png) | ![History](screenshots/history.png) | ![Details](screenshots/details.png) |

| Rates | Settings | Dark theme | Notification |
|---|---|---|---|
| ![Rates](screenshots/rates.png) | ![Settings](screenshots/settings.png) | ![Dark theme](screenshots/dark_theme.png) | ![Notification](screenshots/notification.png) |

## 🏗 Architecture (MVVM)
```
data/          Models, repositories, Room (local/), Retrofit (remote/)
viewmodel/     ViewModels with StateFlow
ui/screens/    Compose screens
ui/components/ Reusable composables
navigation/    Routes, NavHost, BottomBar
work/          WorkManager reminder and notifications
util/          Formatting, CSV writer and parser
```

## 🌐 REST API
- Public API: https://open.er-api.com (base currency KZT)
- Retrofit + Gson, coroutines, StateFlow
- UI states: Loading, Success, Error (with Retry), Empty
- Flags are loaded with Coil

## 💾 Local storage
- **Room**: `ExpenseEntity`, `ExpenseDao` (Create, Read, Update, Delete), `AppDatabase`
- **DataStore**: dark theme and daily reminder preferences

## 📁 File Storage (CSV)
- Export uses the system "Save file" dialog (`CreateDocument`) and writes all expenses to CSV
- Import uses the system "Open file" dialog (`OpenDocument`), validates every row and saves valid expenses to Room
- No storage permission is needed

## ⏰ WorkManager
- A periodic `CoroutineWorker` runs once a day, even when the app is closed
- It calculates today's total from Room and shows a notification
- The reminder is turned on or off in Settings, and the choice is saved in DataStore

## 🛠 Tech stack
Kotlin · Coroutines · Flow / StateFlow · Jetpack Compose (Material 3) · MVVM · Navigation Compose ·
Retrofit + Gson · Coil · Room · DataStore · WorkManager

## ▶️ How to run
1. Clone the repository and open it in Android Studio
2. Sync Gradle
3. Run on an emulator or a device with Android 7.0 (API 24) or newer