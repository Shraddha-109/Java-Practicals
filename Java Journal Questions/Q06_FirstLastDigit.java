import java.util.Scanner;
public class Q06_FirstLastDigit { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter a five digit number:");
int num=sc.nextInt();
System.out.println("First digit = "+num/10000);
System.out.println("Last digit = "+num%10);
} }
