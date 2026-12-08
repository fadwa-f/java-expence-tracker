import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;
import java.util.InputMismatchException;

public class Main{
   private  static ArrayList<Expence> expences = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
    System.out.println("DECEMBERE EXPENCES ");
   while (running) {   

   System.out.println("choose your operation ");
   System.out.println(" 1-add an expence \n 2-delete an expence \n 3-modify an expence \n 4-show all expences \n 5-show totals \n 6-Exit");
   int choice = readInt(scanner);

    switch (choice) {
        case 1 :
                Expence expence1 = createExpence(scanner);
                try {
                addExpence(expence1);
                System.out.println("Expence added!");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            break;
        case 2:
            if (expences.isEmpty()) {
                System.out.println("No expenses to delete.");
                break;
            }

            for (int i = 0; i < expences.size(); i++) {
                 System.out.println(i + " - " + expences.get(i));
            }

            boolean inRange = true;
            while (inRange) {
            System.out.println("Enter the index of the expence to delete ");
            int index = readInt(scanner);
            
            if (index<0 || index>= expences.size()) {
                System.out.println("invalid index ");
            }else{
            expences.remove(index);
            System.out.println(" expence deleted ");
            inRange = false;
            }
            }
            break;
        
        case 3:
            if (expences.isEmpty()) {
                System.out.println(" nothing yet here to modify");
                break;
            }
            for(int i = 0 ; i <= (expences.size()-1) ; i++){
                System.out.println(i + " " + expences.get(i));
            }
            boolean Range = true;
            while (Range) {
                System.out.print("Enter the index of the expense to modify: ");
                int index = readInt(scanner);

                if (index < 0 || index >= expences.size()) {
                    System.out.println("Invalid index. Try again.");
                } else { 
                    System.out.println("Enter the modified version : ");
                    Expence expenceModificated = createExpence(scanner);
                    expences.set(index, expenceModificated);
                    Range = false;
                }
            }

            break;
            
        case 4:
            if(expences.isEmpty()){
                System.out.println("nothing yet to show");
            }
            for (Expence expence : expences) {
                System.out.println(expence.toString());
                
            }
            break;
        case 5 :
            if(expences.isEmpty()){
                System.out.println("nothing here yet ");
                break;
            }
            double total = 0;
            for (Expence expence : expences) {
                total += expence.getAmount();
            }
            System.out.println(" the total spending is : " + total );
            System.out.println("BREAKDOWN BY CATEGORY ");
            for (Category catg : Category.values()) {
                double categorieTotal = 0;
                for (Expence expence : expences) {
                    if (expence.getCategory() == catg) {
                        categorieTotal += expence.getAmount();
                    }
                }
                System.out.println(catg + "'s total is " + categorieTotal);
                
            }
            break;
           
        case 6 :
            System.out.println("Exiting .. ");
            running = false;
            break;
        default:
            System.out.println("Invalid option try 1-5");
    }
}
    
    scanner.close();
}
public static void addExpence(Expence expence){
    if(expence.getAmount() <=0){
        throw new IllegalArgumentException("Expence amount must be greater than 0 ");
    }
    expences.add(expence);
}
public static Expence createExpence(Scanner scanner){
            System.out.println("what is the item ?");
            String item = scanner.nextLine();

            double amount;
             while (true) {
                System.out.println("what is the amount ? ");
                amount = readDouble(scanner);

                if (amount > 0) {
                    break;
                }
                System.out.println("Amount must be greater than 0. Please try again.");
            }

            System.out.println("What category it belongs to ?" + Arrays.toString(Category.values()));
            Category category = readCategory(scanner);
            
            System.out.println("choose your payement method " + Arrays.toString(PayementMethod.values()));
            PayementMethod payment = readPaymentMethod(scanner);

        return new Expence(item, category, amount, payment);
}
public static int readInt(Scanner scanner){
    while (true) {
       try {
        int input = scanner.nextInt();
         scanner.nextLine();
         return input;
    } catch (InputMismatchException e) {
        scanner.nextLine();
        System.out.println("Please enter a valid number");
    }  
    }
}
public static double readDouble(Scanner scanner){
    while (true) {
       try {
        double input = scanner.nextDouble();
         scanner.nextLine();
         return input;
    } catch (InputMismatchException e) {
        scanner.nextLine();
        System.out.println("Please enter a valid number");
    }  
    }
}
public static Category readCategory(Scanner scanner){
    while (true) {
    try {
        String value = scanner.nextLine().trim().toUpperCase();
        return Category.valueOf(value);
    } catch (IllegalArgumentException e) {
        System.out.println("Please enter a valid category");
    }   
    }
    
}
public static PayementMethod readPaymentMethod(Scanner scanner) {
    while (true) {
        try {
            String value = scanner.nextLine().trim().toUpperCase();
            return PayementMethod.valueOf(value);
        } catch (IllegalArgumentException e) {
            System.out.println("Please enter a valid payment method: " + Arrays.toString(PayementMethod.values()));
        }
    }
}
}

