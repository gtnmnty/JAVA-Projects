import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    BudgetManager manager = new BudgetManager();

    // load existing transactions on startup
    // add them to manager somehow — hint: loop and addTransaction()
    List<Transactions> loaded = FileStore.load();
    for (Transactions t : loaded) {
      manager.addTransaction(t);
    }

    boolean running = true;
    while (running) {
      System.out.println("\n—————\t Budget Tracker \t—————");
      System.out.println("1. Add transaction");
      System.out.println("2. View all transactions");
      System.out.println("3. View balance");
      System.out.println("4. Filter by category");
      System.out.println("5. Exit");
      System.out.print("Choose: ");

      String choice = scanner.nextLine();

      switch (choice) {
        case "1":
          try{
            System.out.print("Enter type (INCOME/EXPENSE): ");
            TransactionType type = TransactionType.valueOf(scanner.nextLine().toUpperCase());

            System.out.println("Enter amount: ");
            BigDecimal amount = new BigDecimal(scanner.nextLine());

            System.out.print("Enter category (FOOD, RENT, TRANSPORT, SALARY, UTILITIES, OTHER): ");
            Category category = Category.valueOf(scanner.nextLine().toUpperCase());

            System.out.println("Enter a note: ");
            String note = scanner.nextLine();

            Transactions t = new Transactions(type, amount, category, note );
            manager.addTransaction(t);
            System.out.println("Transaction added successfully!");
          }
          catch (IllegalArgumentException e) {
            System.out.println("Error: Invalid input format or category type. Try again.");
          }
          break;
        case "2":
          System.out.println("—————\tAll Transactions\t—————");
          if(manager.getAll().isEmpty()){
            System.out.println("There are no transaction history.");
          }
          else{
            for(Transactions t: manager.getAll()){
              System.out.println(t.toCSV());
            }
          }
          break;
        case "3":
          System.out.println("Balance: " + manager.getBalance());
          System.out.println("Income: " + manager.getTotalIncome());
          System.out.println("Expenses: " + manager.getTotalExpenses());
          break;
        case "4":
          try {
            System.out.println("Enter a category: ");
            Category cat = Category.valueOf(scanner.nextLine().toUpperCase());

            System.out.println("-----\t Filtered \t-----");
            int count = 0;
            for(Transactions t: manager.getAll()){
              if(t.getCategory() == cat){
                System.out.println(t.toCSV());
                count++;
              }
            }
            if(count == 0) System.out.println("No transactions found in this category.");
          } catch(IllegalArgumentException e){
            System.out.println("No transactions found in this category.");
          }
          break;
        case "5": running = false; break;
        default: System.out.println("Invalid choice.");
      }
    }

    // save on exit
    System.out.println("Saving " + manager.getAll().size() + " transactions...");
    FileStore.save(manager.getAll());
    scanner.close();
  }
}