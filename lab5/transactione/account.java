package transactione;

public class account {
private int accountNumber;
private double balance;
private double totalDeposited = 0;
private double totalWithdrawn = 0;

public account(int accountNumber, double balance) {
this.accountNumber = accountNumber;
this.balance = balance;
}

public int getAccountNumber() { 
     return accountNumber; 
     }
public double getBalance() { 
  return balance; 
  }
public double getTotalDeposited() { 
     return totalDeposited; 
     }
public double getTotalWithdrawn() { 
     return totalWithdrawn; 
     }

public void deposit(double amount) {
balance += amount;
totalDeposited += amount;
System.out.println("Deposited: " + amount);
}

public void withdraw(double amount) {
   if (amount > balance) {
       System.out.println("Insufficient balance");
     }
      else {
        balance -= amount;
        totalWithdrawn += amount;
        System.out.println("Withdrawn: " + amount);
     }
   }
  }             
      