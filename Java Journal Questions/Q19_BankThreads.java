class Bank {int balance=10000;
 synchronized void deposit(int amount){balance+=amount;System.out.println("Deposited: "+amount);System.out.println("Balance after deposit: "+balance);}
 synchronized void withdraw(int amount){if(balance>=amount){balance-=amount;System.out.println("Withdrawn: "+amount);System.out.println("Balance after withdrawal: "+balance);}else System.out.println("Insufficient Balance");}
}
class Deposit extends Thread {Bank b; Deposit(Bank b){this.b=b;} public void run(){b.deposit(5000);}}
class Withdraw extends Thread {Bank b; Withdraw(Bank b){this.b=b;} public void run(){b.withdraw(3000);}}
public class Q19_BankThreads { public static void main(String[] args) {
Bank b=new Bank(); Deposit d=new Deposit(b); Withdraw w=new Withdraw(b); d.start(); w.start();
} }
