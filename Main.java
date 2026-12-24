import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== PERSONAL EXPENSE TRACKER =====");

        Scanner sc = new Scanner(System.in);

        ArrayList<Expense> expenses = new ArrayList<>();

        File file = new File("expenses.txt");

        if (file.exists()) {
            try (Scanner fileScanner = new Scanner(file)) {

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                Expense e = new Expense(
                    data[0],
                    Double.parseDouble(data[1]),
                    data[2]
                );

                expenses.add(e);
            }
        } catch (Exception ex) {
            System.out.println("Error loading expenses.");
        }
    }


        int choice;

        do {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. View Total Expenses");
            System.out.println("5. View Category-wise Expenses");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    // Add Expense

                    // we need to ask the user how many expenses they want to enter.
                    System.out.print("Enter number of expenses: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 1; i <= n; i++) {
                        System.out.print("Enter expense name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        // Take input for category
                        System.out.print("Enter category: ");
                        String category = sc.nextLine();

                        Expense e1 = new Expense(name, amount, category);
                        expenses.add(e1);


                        try {
                            FileWriter fw = new FileWriter("expenses.txt", true);
                            fw.write(name + "," + amount + "," + category + "\n");
                            fw.close();

                            System.out.println("Expense saved successfully.");

                        } catch (Exception ex) {
                            System.out.println("Error saving expense.");
                        }
                    }
                    break;

                case 2:
                    // View Expenses

                    if (expenses.isEmpty()) {
                        System.out.println("No expenses found.");
                    } else {
                        for (Expense e : expenses) {
                            System.out.println("Name: " + e.name);
                            System.out.println("Amount: " + e.amount);
                            System.out.println("Category: " + e.category);
                            System.out.println("----------------");
                        }
                    }

                    break;

                case 3:
                    // Delete Expense

                    System.out.print("Enter expense name to delete: ");
                    String deleteName = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < expenses.size(); i++) {
                        if (expenses.get(i).name.equalsIgnoreCase(deleteName)) {
                            expenses.remove(i);
                            found = true;
                            System.out.println("Expense deleted successfully.");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Expense not found.");
                    }


                    if (found) {
                        try {
                        FileWriter fw = new FileWriter("expenses.txt");

                        for (Expense e : expenses) {
                            fw.write(e.name + "," + e.amount + "," + e.category + "\n");
                        }

                        fw.close();
                        System.out.println("Expense file updated.");
                        } catch (Exception ex) {
                            System.out.println("Error updating file.");
                        }
                    }
                    break;

                case 4:
                    // View Total Expenses
                    
                    double total = 0;

                    for (Expense e : expenses) {
                        total += e.amount;
                    }

                    System.out.println("Total Expenses: " + total);
                    break;
                
                case 5:

                    // Category-wise Expenses
                    
                    ArrayList<String> printedCategories = new ArrayList<>();

                    for (Expense e : expenses) {

                        if (printedCategories.contains(e.category.toLowerCase())) { 
                            continue;
                        }
                        double categoryTotal = 0;

                        for (Expense e2 : expenses) {
                            if (e.category.equalsIgnoreCase(e2.category)) {
                                categoryTotal += e2.amount;
                            }
                        }

                        System.out.println(e.category + ": " + categoryTotal);
                        printedCategories.add(e.category.toLowerCase());
                    }
    
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
                }

            } while (choice != 6);

        sc.close();
    }
}