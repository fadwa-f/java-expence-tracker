import java.time.LocalDate;

public class Expence {
    private String date;
    private String item;
    private double amount;
    private Category category;
    private PayementMethod payment;

   public Expence(String item , Category category , double amount , PayementMethod payment){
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
   public PayementMethod getPayment() {
       return payment;
   }
   @Override
    public String toString() {
        return String.format("[%s] %s - %.2f MAD  (%s | %s)", date, item, amount, category, payment);
    }}
    
