package reporte;

import transactione.account;

public class transactionreport {
    public void generate(account a) {
   System.out.println("\n--- Transaction Report ---");
   System.out.println("Account Number : " + a.getAccountNumber());
   System.out.println("Total Deposited : " + a.getTotalDeposited());
   System.out.println("Total Withdrawn : " + a.getTotalWithdrawn());
   System.out.println("Current Balance : " + a.getBalance());
  }
 }