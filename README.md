<<<<<<< HEAD
# SpendWise – Premium Fintech Expense Tracker App

SpendWise has been fully redesigned and upgraded to feature a stunning, professional dark navy fintech interface inspired by modern banking dashboards.

---

## 🎨 Design & UI/UX Highlights

- **Dark Navy Theme**: Background (`#080D2B`), secondary cards (`#18264F`), bright teal accents (`#20D6A4`), and blue-to-pink gradient cards (`#2488E8` to `#E66AB8`).
- **Gradient Balance Card**: Large rounded card displaying Net Balance, Income (green indicator), and Expense (pink indicator).
- **Custom Bottom Navigation Bar**: 5 destination tabs with a glowing center floating `+` button for quick transaction entry:
  1. **Home** (Dashboard)
  2. **Stats** (Financial analytics & category breakdown)
  3. **Add** (Center floating Action Button)
  4. **Wallet** (Financial records with search & filters)
  5. **Profile** (User account, Dark Mode toggle, and Logout)

---

## 📱 Screens & Features

1. **Splash Screen**: Branded loading screen.
2. **Login & Registration**: Secure Firebase email/password authentication with Forgot Password recovery.
3. **Home Dashboard**: Total balance, income, expense summary, budget progress bar, and recent transactions.
4. **Statistics Screen**: Real-time spending breakdown by category and monthly summaries.
5. **Add Transaction**: Dark-themed form for logging expenses and income with date picker and categories.
6. **Wallet Screen**: Full transaction history with search, category filtering, editing, and deletion.
7. **Profile & Settings**: Dark theme toggle, budget management, and account logout.

---

## 🛠️ Technology Stack
- Java
- XML & Material Design
- Firebase Authentication
- SQLite Database (`DatabaseHelper`)
- RecyclerView & Custom Adapters
- Android Notifications & FCM Support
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
