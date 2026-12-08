import java.time.LocalDate;

public class Expense {
    private String date;
    private String item;
    private double amount;
    private Category category;
    private PaymentMethod payment;

   public Expense(String item , Category category , double amount , PaymentMethod payment){
    this.item = item;
    this.amount = amount;
    this.category = category;
    this.payment = payment;
    this.date = LocalDate.now().toString();
   } 

   public Category getCategory(){
    return category;
   }
   public void setCategory(Category category){
    this.category = category;
   }
   public String getDate() {
       return date;
   }
   public double getAmount() {
       return amount;
   }
   public String getItem() {
       return item;
   }
   public PaymentMethod getPayment() {
       return payment;
   }
   @Override
    public String toString() {
        return String.format("[%s] %s - %.2f MAD  (%s | %s)", date, item, amount, category, payment);
    }}
    
