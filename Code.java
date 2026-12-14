import java.util.*;
public class Code{
     public static void main(String arg[]){

     }
}

// SOLID  
// S: Single Resposibility Principle
// O: Open Close Principle
// L: Liskov Subtitution Principle
// I: Interface Segregation 
// D: Dependency Inversion Priciple 


// SRP: The class should serve only one 

// BankAccount -> Saving, FD, Current 
// deposit, withdrawableAmount


class NonWithdrawableAccount{
      int Balance;

      NonWithdrawableAccount(int Balance){
          this.Balance=Balance;
      }

      void showBalance(int Balance){
          System.out.println("The Current Balance: "+ this.Balance);
      }

}

class WithdrawableAccount{
     int deposit;


}

class SavingAccount{

}
class FDAccount{

}
class Current{

}

