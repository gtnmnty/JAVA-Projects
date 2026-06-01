import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.io.File;

public class FileStore {
  private static final String FILE_PATH = "budget.csv";

  public static List<Transactions> load(){
    List<Transactions> transactions = new ArrayList<>();
    File file = new File(FILE_PATH);
    if (!file.exists()) return transactions;

    try(BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))){
      String line;

      while((line = reader.readLine()) != null){
        if(line.trim().isEmpty()) continue;

        try{
          Transactions transaction = Transactions.fromCSV(line);
          transactions.add(transaction);
        } catch (Exception e){
            System.err.println("Error parsing line: " + line + " -> " + e.getMessage());
        }
      }
    } catch (IOException e) {
      System.err.println("Error opening or reading budget.csv: " + e.getMessage());
    }

    return transactions;
  }

  public static void save(List<Transactions> transactions){
    System.out.println("Writing to: " + new File(FILE_PATH).getAbsolutePath());
    try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))){
      for(Transactions t: transactions){
        writer.write(t.toCSV());
        writer.newLine();
      }
      System.out.println("Done writing.");
    } catch (IOException e) {
      System.err.println("Save error: " + e.getMessage());
    }
  }
}