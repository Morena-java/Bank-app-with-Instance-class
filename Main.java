import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Account Acc = new Account();
        Acc.name = "Morena";
        Acc.Surname = "Java";
        Acc.setPin(24);

        UserBalance Balance = new UserBalance(23455.56, 1500, 34523, 24453, "Available Amount", "Decline");

        System.out.println("***********************************");
        System.out.println("Welcome To Banking World.");
        System.out.println("How Can We help You?");
        System.out.println("Please Enter Your Name: ");
        Scanner Sc = new Scanner(System.in);

        Acc.name = Sc.nextLine();

        System.out.println("Hello Valued Client: " + Acc.name + Acc.Surname);
        System.out.println("Your Available Balance (1) : " + Balance.balance);
        System.out.println("Your WithdrawalLimit (2) : " + Balance.withdrawLimit);



    }

}
