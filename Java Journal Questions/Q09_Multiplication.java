import java.util.Scanner;
class Multiplication {
 int arr[]=new int[5];
 void input(){ Scanner sc=new Scanner(System.in); System.out.println("Enter 5 elements:"); for(int i=0;i<5;i++) arr[i]=sc.nextInt(); }
 void calculate(){ int product=1; for(int i=0;i<5;i++) product*=arr[i]; System.out.println("Multiplication of all elements = "+product); }
}
public class Q09_Multiplication { public static void main(String[] args) {
Multiplication obj=new Multiplication(); obj.input(); obj.calculate();
} }
