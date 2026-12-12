# 💰 Personal Expense Tracker

A Java-based console application designed to simplify personal expense management through expense tracking, category-wise analysis, monthly summaries, and report generation.

![Java](https://img.shields.io/badge/Java-Programming-orange)
![Project](https://img.shields.io/badge/Project-Personal%20Expense%20Tracker-blue)
![Status](https://img.shields.io/badge/Status-Completed-success)

---

## 📌 Overview

The **Personal Expense Tracker** is a beginner-friendly Java application that allows users to record, organize, search, and analyze their daily expenses.

The application uses Object-Oriented Programming concepts, ArrayList collections, and file handling to manage expense records and maintain data even after the application is closed.

## ✨ Features

- **Add Expenses:** Record expenses with amount, category, description, and date.
- **View Expenses:** Display all recorded expenses.
- **Total Calculation:** Calculate the overall amount spent.
- **Category-wise Analysis:** View spending grouped by category.
- **Search Expenses:** Find expenses using category or date.
- **Delete Expenses:** Remove unwanted expense records.
- **Monthly Summary:** Calculate expenses for a selected month.
- **Expense Reports:** Generate reports showing total expenses, highest expense, and lowest expense.
- **File Storage:** Save expense records in a text file.
- **Data Recovery:** Load previously saved expenses when the application starts.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| OOP | Organizing application components |
| ArrayList | Managing expense records |
| File Handling | Saving and retrieving expenses |
| Scanner | Reading user input |

## 📂 Project Structure

```text
Personal-Expense-Tracker/
│
├── src/
│   ├── Main.java
│   ├── Expense.java
│   └── ExpenseManager.java
│
├── data/
│   └── expenses.txt
│
├── README.md
└── .gitignore
```

## ⚙️ Application Workflow

1. Launch the application.
2. Previously saved expenses are loaded from the data file.
3. Select an operation from the menu.
4. Add, view, search, or delete expense records.
5. Calculate monthly and category-wise spending.
6. Generate an expense report.
7. Expense records are stored for future use.

## ▶️ How to Run

**Prerequisites**
- Java Development Kit (JDK) installed.
- Visual Studio Code or any Java-supported IDE.

**Steps**

1. Clone the repository:

   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   ```

2. Open the project folder.

3. Compile the Java files:

   ```bash
   javac -d out src/*.java
   ```

4. Run the application:

   ```bash
   java -cp out Main
   ```

## 📊 Sample Expense Report

```text
===== EXPENSE REPORT =====

Total number of expenses: 5
Total amount spent: 1200.0
Highest expense: 400.0
Lowest expense: 100.0
```

*Sample values are for demonstration purposes.*

## 🚀 Future Enhancements

- Database integration using MySQL.
- Graphical User Interface (GUI).
- User authentication.
- Visual expense analytics and charts.
- Export expense reports to PDF or Excel.

## 🎯 Learning Outcomes

Through this project, I practiced:

- Java Object-Oriented Programming.
- Classes, objects, and constructors.
- ArrayList and collection handling.
- Methods and conditional logic.
- File reading and writing.
- Menu-driven application development.

## 👩‍💻 Author

**Karthiyayini M**

Java Developer | Aspiring Software Engineer

---

⭐ If you find this project useful, feel free to star the repository!