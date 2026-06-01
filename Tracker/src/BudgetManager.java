import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BudgetManager {
  private List<Transactions> transactions = new ArrayList<>();

  public void addTransaction(Transactions transaction){
    transactions.add(transaction);
  }

  public List<Transactions> getAll(){
  return transactions;
  }

  public BigDecimal getBalance(){
    return getTotalIncome().subtract(getTotalExpenses());
  }

  public List<Transactions> filterByCategory(Category category){
    List<Transactions> listFiltered = new ArrayList<>();

    for(Transactions t: transactions){
      if(t.getCategory() == category){
        listFiltered.add(t);
      }
    }

    return listFiltered;
  }

  public BigDecimal getTotalIncome(){
    BigDecimal total = BigDecimal.ZERO;
    for(Transactions t: transactions){
      if(t.getType() == TransactionType.INCOME){
        total = total.add(t.getAmount());
      }
    }
    return total;
  }

  public BigDecimal getTotalExpenses(){
    BigDecimal totalExpense = BigDecimal.ZERO;

    for(Transactions t: transactions){
      if(t.getType() == TransactionType.EXPENSE){
        totalExpense = totalExpense.add(t.getAmount());
      }
    }

    return totalExpense;
  }
}
