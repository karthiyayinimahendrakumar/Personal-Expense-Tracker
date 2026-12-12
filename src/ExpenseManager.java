
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.File;
import java.util.Scanner;


public class ExpenseManager {

    ArrayList<Expense> expenses = new ArrayList<>();
    void loadExpenses() {

    try {
        File file = new File("data/expenses.txt");

        if (!file.exists()) {
            return;
        }

        Scanner reader = new Scanner(file);

        while (reader.hasNextLine()) {

            String line = reader.nextLine();

            String[] details = line.split(",");

            double amount = Double.parseDouble(details[0]);
            String category = details[1];
            String description = details[2];
            String date = details[3];

            Expense expense = new Expense(
                amount, category, description, date
            );

            expenses.add(expense);
        }

        reader.close();

        System.out.println("Saved expenses loaded successfully!");

    } catch (Exception e) {
        System.out.println("Error loading expenses: " + e.getMessage());
    }
}

    void addExpense(Expense expense) {

    expenses.add(expense);

    try {
        BufferedWriter writer = new BufferedWriter(
            new FileWriter("data/expenses.txt", true)
        );

        writer.write(
            expense.amount + "," +
            expense.category + "," +
            expense.description + "," +
            expense.date
        );

        writer.newLine();
        writer.close();

        System.out.println("Expense added and saved successfully!");

    } catch (IOException e) {
        System.out.println("Error saving expense: " + e.getMessage());
    }
}

    void viewExpenses() {

        for (int i = 0; i < expenses.size(); i++) {

            Expense e = expenses.get(i);

            System.out.println("Amount: " + e.amount);
            System.out.println("Category: " + e.category);
            System.out.println("Description: " + e.description);
            System.out.println("Date: " + e.date);

            System.out.println("----------------------");
        }
    }
    void calculateTotal() {

    double total = 0;

    for (int i = 0; i < expenses.size(); i++) {

        Expense e = expenses.get(i);

        total = total + e.amount;
    }

    System.out.println("Total Expenses: " + total);
}
void calculateCategoryWise() {

    for (int i = 0; i < expenses.size(); i++) {

        Expense current = expenses.get(i);

        boolean alreadyChecked = false;

        for (int k = 0; k < i; k++) {

            if (expenses.get(k).category.equals(current.category)) {
                alreadyChecked = true;
                break;
            }
        }

        if (!alreadyChecked) {

            double categoryTotal = 0;

            for (int j = 0; j < expenses.size(); j++) {

                Expense e = expenses.get(j);

                if (current.category.equals(e.category)) {
                    categoryTotal += e.amount;
                }
            }

            System.out.println(current.category + ": " + categoryTotal);
        }
    }
}
void searchByCategory(String category) {

    boolean found = false;

    for (int i = 0; i < expenses.size(); i++) {

        Expense e = expenses.get(i);

        if (e.category.equalsIgnoreCase(category)) {

            System.out.println("Amount: " + e.amount);
            System.out.println("Description: " + e.description);
            System.out.println("Date: " + e.date);

            System.out.println("----------------------");

            found = true;
        }
    }

    if (!found) {
        System.out.println("No expenses found in this category.");
    }
}
void searchByDate(String date) {

    boolean found = false;

    for (int i = 0; i < expenses.size(); i++) {

        Expense e = expenses.get(i);

        if (e.date.equals(date)) {

            System.out.println("Amount: " + e.amount);
            System.out.println("Category: " + e.category);
            System.out.println("Description: " + e.description);

            found = true;
        }
    }

    if (!found) {
        System.out.println("No expenses found on this date.");
    }
}
void deleteExpense(int position) {

    if (position >= 1 && position <= expenses.size()) {

        expenses.remove(position - 1);

        System.out.println("Expense deleted successfully!");

    } else {

        System.out.println("Invalid expense position!");
    }
}
void calculateMonthlyExpense(String monthYear) {

    double monthlyTotal = 0;

    for (int i = 0; i < expenses.size(); i++) {

        Expense e = expenses.get(i);

        String expenseMonthYear = e.date.substring(3);

        if (expenseMonthYear.equals(monthYear)) {

            monthlyTotal = monthlyTotal + e.amount;
        }
    }

    System.out.println("Monthly Total: " + monthlyTotal);
}
void generateExpenseReport() {

    if (expenses.isEmpty()) {
        System.out.println("No expenses available!");
        return;
    }

    double total = 0;
    double highest = expenses.get(0).amount;
    double lowest = expenses.get(0).amount;

    for (int i = 0; i < expenses.size(); i++) {

        double amount = expenses.get(i).amount;

        total = total + amount;

        if (amount > highest) {
            highest = amount;
        }

        if (amount < lowest) {
            lowest = amount;
        }
    }

    System.out.println("\n===== EXPENSE REPORT =====");
    System.out.println("Total number of expenses: " + expenses.size());
    System.out.println("Total amount spent: " + total);
    System.out.println("Highest expense: " + highest);
    System.out.println("Lowest expense: " + lowest);
}
}
