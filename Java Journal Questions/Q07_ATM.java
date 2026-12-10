import java.util.Scanner;
public class Q07_ATM { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int balance=5000, amount;
System.out.println("----- ATM MENU -----\n1. Balance\n2. Deposit Money\n3. Withdraw Money\n4. Exit");
System.out.println("Enter your choice:");
switch(sc.nextInt()){
 case 1: System.out.println("Balance = Rs. "+balance); break;
 case 2: System.out.println("Enter deposit amount:"); amount=sc.nextInt(); if(amount>0) balance+=amount; System.out.println("New Balance = Rs. "+balance); break;
 case 3: System.out.println("Enter withdrawal amount:"); amount=sc.nextInt(); if(amount>0 && amount<=balance){balance-=amount; System.out.println("New Balance = Rs. "+balance);} else System.out.println("Insufficient Balance"); break;
 case 4: System.out.println("Thank You!"); break;
 default: System.out.println("Invalid Choice");
}
} }
