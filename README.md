<<<<<<< HEAD
# SpendWise – Premium Fintech Expense Tracker App

SpendWise is a fully completed, professional-grade personal finance application built with Java, XML, Firebase Authentication, SQLite Database, RecyclerView, Android Notifications, and Material Design.

---

## 🎨 Professional Design System & Color Palette

- **Primary Navy**: `#142D4E`
- **Secondary Teal**: `#18A999`
- **Background**: `#F4F7FB`
- **White Cards**: `#FFFFFF`
- **Primary Text**: `#26364A`
- **Secondary Text**: `#8492A6`
- **Income Green**: `#16A879`
- **Expense Red**: `#EF6461`
- **Warning Orange**: `#F59E0B`
- **Divider**: `#E8EDF3`

---

## 📱 Features & Screens

1. **Splash Screen**: Branded loading screen with financial wallet symbol & tagline.
2. **Login & Registration**: Secure Firebase email/password authentication with Forgot Password recovery and logo branding.
3. **Main Dashboard**: Net balance, income/expense summary, floating gradient card, monthly budget progress bar, quick action buttons, and recent transactions.
4. **Add Expense & Add Income**: Form validation, category selection, date picker, and SQLite persistence.
5. **Statistics Screen**: Real-time spending breakdown by category and financial analytics.
6. **Wallet & History Screen**: Comprehensive transaction logs with search, category filtering, editing, and deletion.
7. **Budget Management**: Set monthly budgets, track spending, and receive automated warnings at 80% utilization and when exceeded.
8. **Profile & Settings**: Dark mode toggle (`AppCompatDelegate`), budget management, notification preferences, and account logout.

---

## 🛠️ Technology Stack
- Java
- XML Layouts & Material Components
- Firebase Authentication
- SQLite Database (`DatabaseHelper`)
- RecyclerView & Custom Adapters
- Android Notifications & Cloud Messaging Service
- SharedPreferences (Session & Settings Persistence)
=======

# 💰 SpendWise – Smart Expense Tracker

<p align="center">
  <strong>Track Your Money. Manage Your Expenses. Build Better Financial Habits.</strong>
</p>

<p align="center">
  A modern Android application designed to help users manage their daily income, expenses, and monthly budgets through a simple and elegant interface.
</p>

---

## 📱 About the Project

**SpendWise** is a personal finance management Android application developed using **Java and XML in Android Studio**.

The application helps users keep track of their financial activities, monitor spending habits, manage budgets, and maintain a clear overview of their money.

With Firebase Authentication, local SQLite database storage, and notification support, SpendWise provides a convenient and organized way to manage personal finances.

## ✨ Key Features

- 🔐 **Firebase Authentication** – Secure user registration and login.
- 📊 **Financial Dashboard** – View total balance, income, and expenses.
- 💸 **Expense Management** – Add, edit, and delete daily expenses.
- 💰 **Income Management** – Record and manage income transactions.
- 📋 **Transaction History** – View financial activities in an organized list.
- 🏷️ **Expense Categories** – Organize spending into different categories.
- 🎯 **Budget Management** – Set monthly budgets and monitor spending.
- 🔔 **Smart Notifications** – Receive budget alerts and expense reminders.
- 📈 **Spending Analytics** – Understand spending patterns through visual summaries.
- 🌙 **Dark Mode** – Enjoy a comfortable dark-themed interface.
- 👤 **User Profile** – Manage personal account information.

## 🎨 User Interface

SpendWise features a modern fintech-inspired interface with:

- Premium dark navy theme.
- Attractive gradient balance cards.
- Colorful transaction category icons.
- Clean typography and rounded cards.
- Modern bottom navigation.
- User-friendly layouts and interactions.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| XML | User interface design |
| Android Studio | Development environment |
| Firebase Authentication | User authentication |
| SQLite | Local database management |
| RecyclerView | Transaction list display |
| Android Notifications | Budget alerts and reminders |
| Material Design | Modern UI components |
| Git & GitHub | Version control |

## 📂 Project Structure

```text
SpendWise/
│
├── app/
│   ├── src/main/
│   │   ├── java/
│   │   │   └── com/spendwise/app/
│   │   │       ├── activities/
│   │   │       ├── adapters/
│   │   │       ├── database/
│   │   │       ├── models/
│   │   │       ├── notifications/
│   │   │       └── utils/
│   │   │
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── drawable/
│   │   │   ├── values/
│   │   │   └── mipmap/
│   │   │
│   │   └── AndroidManifest.xml
│   │
│   └── google-services.json
│
├── build.gradle
├── settings.gradle
└── README.md
```

## 🚀 Getting Started

Follow these steps to run SpendWise locally.

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/SpendWise.git
```

### 2. Open in Android Studio

- Open Android Studio.
- Select **Open Project**.
- Choose the SpendWise project folder.
- Wait for Gradle Sync to complete.

### 3. Configure Firebase

- Open the [Firebase Console](https://console.firebase.google.com/).
- Create a Firebase project.
- Register your Android application.
- Enable Email/Password Authentication.
- Download the `google-services.json` configuration file.
- Place it inside the app directory.

```text
SpendWise/app/google-services.json
```

### 4. Run the Application

- Connect an Android device or start an emulator.
- Allow Gradle Sync to finish.
- Click the **Run ▶** button.
- Register an account and start managing your finances.

## 🗄️ Database

SpendWise uses SQLite for local financial data management.

The database is designed to store:

- Transaction ID
- User ID
- Transaction amount
- Transaction type
- Category
- Description
- Transaction date

Firebase Authentication manages user accounts, while SQLite stores transaction records locally.

## 🔔 Notification System

SpendWise supports Android notifications for financial reminders and budget monitoring.

Examples include:

- Monthly budget reminders.
- Spending threshold alerts.
- Budget limit exceeded warnings.
- Expense reminders.

Firebase Cloud Messaging can additionally support remote notifications when configured with an appropriate message-sending service.

## 🔮 Future Improvements

- Cloud synchronization of financial records.
- Export transactions to PDF and Excel.
- Advanced financial analytics.
- Recurring expense management.
- Multiple currency support.
- Savings goals and financial planning.
- Biometric authentication.

## 🎓 Academic Project

**Project Name:** SpendWise – Smart Expense Tracker  
**Project Type:** Open Ended Android Application Development Lab  
**Platform:** Android  
**Language:** Java  
**UI Design:** XML  
**IDE:** Android Studio  

Developed as an academic project to demonstrate Android application development, database integration, authentication, UI/UX design, and mobile notification functionality.

## 👩‍💻 Developer

**Safa Waseem**

- GitHub: [@safa699](https://github.com/safa699)
- LinkedIn: [Safa Waseem](https://www.linkedin.com/in/safa-waseem-b67417421/)

---

<p align="center">
  <strong>SpendWise – Take Control of Your Money! 💚</strong>
</p>

<p align="center">
  Made with ❤️ using Java and Android Studio.
</p>
>>>>>>> 7d7d6af769ff037b836bba6b04b373b622e33c15
>>>>>>> f9ea919ba73fec05ff6ae4b3af7f4eaa5a7a7756
