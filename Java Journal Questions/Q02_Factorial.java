import java.util.Scanner;
class Factorial {
 int num, fact=1;
 Factorial(int num){this.num=num;}
 void calculate(){for(int i=1;i<=num;i++) fact*=i;}
 void display(){System.out.println("Factorial = "+fact);}
}
public class Q02_Factorial { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number:");
Factorial f=new Factorial(sc.nextInt()); f.calculate(); f.display();
} }
