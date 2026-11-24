import transactione.account;
import reporte.transactionreport;ssw
 
public class Main {
  public static void main(String[] args) {
  account acc = new account(101, 5000);

   acc.deposit(2000);
   acc.withdraw(1500);
   acc.withdraw(10000);

  transactionreport r = new transactionreport();
   r.generate(acc);
}
}
