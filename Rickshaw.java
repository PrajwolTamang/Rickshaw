import java.util.Scanner;

public class Rickshaw {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        double base = 100;
        double minuteRate = 10;
        double localDiscount = 55;
        double nightCharge = 100;
        double kilometerRate = 50;
        
        
        System.out.print("Enter kilometer: ");
        double kilometer = scan.nextDouble();
        
        System.out.print("Enter minutes: ");
        double min = scan.nextDouble();
        
        System.out.print("local or not true/false: ");
        boolean local = scan.nextBoolean();
        
        System.out.print("At Night? true/false: ");
        boolean night = scan.nextBoolean();
        
        double total = base + (kilometer * kilometerRate) + (min * minuteRate);

        total -= local && (kilometer >= 30) ? localDiscount : 0;
        
        total += night ? nightCharge : 0;
        
        System.out.println("Your total is: Rs. " + total);
        
        scan.close();
    }
}