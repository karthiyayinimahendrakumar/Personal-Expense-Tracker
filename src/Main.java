
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        manager.loadExpenses();
        System.out.println("Current location: " + System.getProperty("user.dir"));

        int choice = 0;

        while (choice != 9) {

            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Calculate Total Expenses");
            System.out.println("4. Category-wise Expenses");
            System.out.println("5. Search by Category");
            System.out.println("6. Search by Date");
            System.out.println("7. Delete Expense");
            System.out.println("8. Calculate Monthly Expenses");
            System.out.println("9. Exit");
            System.out.println("10. Generate Expense Report");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    Expense expense = new Expense(
                        amount, category, description, date
                    );

                    manager.addExpense(expense);
                    break;

                case 2:
                    System.out.println("\nAll Expenses:");
                    manager.viewExpenses();
                    break;

                case 3:
                    manager.calculateTotal();
                    break;

                case 4:
                    manager.calculateCategoryWise();
                    break;

                case 5:
                    System.out.print("Enter category to search: ");
                    String searchCategory = sc.nextLine();

                    manager.searchByCategory(searchCategory);
                    break;

                case 6:
                    System.out.print("Enter date to search: ");
                    String searchDate = sc.nextLine();

                    manager.searchByDate(searchDate);
                    break;

                case 7:
                    System.out.print("Enter position to delete: ");
                    int position = sc.nextInt();

                    manager.deleteExpense(position);
                    break;

                case 8:
                    System.out.print("Enter month (MM-YYYY): ");
                    String monthYear = sc.next();

                    manager.calculateMonthlyExpense(monthYear);
                    break;

                case 9:
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    break;
                case 10:
                    manager.generateExpenseReport();
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
