public class UserBalance {
    double balance;
    int withdrawLimit;
    int deposit;
    int transfer;
    String message, message2;
    UserBalance(double balance, int withdrawLimit, int deposit,int transfer, String message, String message2){
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
        this.deposit = deposit;
        this.transfer = transfer;
        this.message = "This is Your Personal Account Details";
        this.message2 = message2;


    }




}
