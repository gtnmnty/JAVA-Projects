import java.util.UUID;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Transactions {
  private UUID id;
  private TransactionType type;
  private BigDecimal amount;
  private Category category;
  private String note;
  private LocalDate date;

  public Transactions(TransactionType type, BigDecimal amount, Category category, String note) {
    this.id = UUID.randomUUID();
    this.type = type;
    this.amount = amount;
    this.category = category;
    this.note = note;
    this.date = LocalDate.now();
  }

  public Transactions(UUID id, TransactionType type, BigDecimal amount, Category category, String note, LocalDate date) {
    this.id = id;
    this.type = type;
    this.amount = amount;
    this.category = category;
    this.note = note;
    this.date = date;
  }

  public UUID getId(){ return this.id; }
  public BigDecimal getAmount(){ return this.amount; }
  public TransactionType getType(){ return this.type; }
  public Category getCategory(){ return this.category; }
  public String getNote(){ return this.note; }
  public LocalDate getDate() { return this.date; }

  public String toCSV(){
    return id + "|" + type + "|" + amount + "|" + category + "|" + note + "|" + date;
  }

  public static Transactions fromCSV(String line){
    String[] parts = line.split("\\|");
    UUID id = UUID.fromString(parts[0]);
    TransactionType type = TransactionType.valueOf(parts[1]);
    BigDecimal amount = new BigDecimal(parts[2]);
    Category category = Category.valueOf(parts[3]);
    String note = parts[4];
    LocalDate date = LocalDate.parse(parts[5]);

    return new Transactions(id, type, amount, category, note, date);
  }
}
