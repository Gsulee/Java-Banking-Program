import java.util.Scanner;

public class Bank{
  static Scanner cn = new Scanner(System.in);
  public static void main(String[] args) {

    double balance = 0;
    int choice;
    boolean isRunning = true;

    do {

      System.out.println("*****************");
      System.out.println("BANKING PROGRAM");
      System.out.println("*****************");
      System.out.println("1. VIEW BALANCE");
      System.out.println("2. MAKE A DEPOSIT");
      System.out.println("3. WITHDRAW MONEY");
      System.out.println("4. EXIT");
      System.out.print("Enter a choice (1-4): " );
      choice = cn.nextInt();

      switch (choice) {
        case 1 -> showBalance(balance);
        case 2 -> balance += makeDeposit();
        case 3 -> balance -= withdrawMoney(balance);
        case 4 -> isRunning = false;
      
        default -> System.out.println("INVALID OPTION!");
      }

    } while (isRunning);
    System.out.println("******************************");
    System.out.println("THANK YOU FOR BANKING WITH US!");
    System.out.println("******************************");
    
  }
  static void showBalance(double balance){
    System.out.println("*****************");
    System.out.printf("$%.2f\n",balance);
  }
  static double makeDeposit(){
 double amount;
    System.out.print("Enter amount to deposit: ");
    amount = cn.nextDouble();

    if (amount < 0) {
      System.out.println("Amount can't be less than zero!");
      return 0;
    }
    return amount;
  }
  static double withdrawMoney(double balance){
    double amount;

    System.out.print("Enter an amount to withdraw: ");
    amount = cn.nextDouble();

    if (amount > balance) {
      System.out.println("Insufficient balance!");
      return 0;
    }
    else if (amount <= 0) {
      System.out.println("Please, enter a valid amount!");
      return 0;
    }
    else{
      System.out.println("Withdraw Successfully!");
    }
    return amount;
  }
}
