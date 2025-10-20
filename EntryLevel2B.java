import java.util.Scanner;

public class EntryLevel2B {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter your year of birth!");
        int year = sc.nextInt();
        if (year >= 2025 || year <= 1900){
            System.out.println("Please enter a valid year of birth!");
            year = sc.nextInt();
        }

        System.out.println("Please enter your month of birth!");
        int month = sc.nextInt();
        if (month > 12 || month <=0){
            System.out.println("Please enter a valid month!");
            month = sc.nextInt();
        }

        System.out.println("Please enter your day of birth!");
        int day = sc.nextInt();
        if (day > 30 || day <=0){
            System.out.println("Please enter a valid day!");
            day = sc.nextInt();
        }

        int currentyear = 2025;
        int currentmonth = 10;
        int currentday = 19;

        int dayslived = (currentyear - year) * 365 + (currentmonth - month) * 30 + (currentday - day);
        int monthslived = dayslived / 30;
        int weekslived = dayslived / 7;

        System.out.println("You have lived " +dayslived+ " days, " +monthslived+ " months and " +weekslived+ " weeks!");
    
    sc.close();
    }
}
