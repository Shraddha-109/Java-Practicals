import java.util.Scanner;
class Sum {
 int num, sum=0;
 Sum(int num){this.num=num;}
 void sumdigit(){while(num>0){sum+=num%10; num/=10;}}
 void display(){System.out.println("Sum of digits = "+sum);}
}
public class Q01_Sum { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number:");
Sum s=new Sum(sc.nextInt()); s.sumdigit(); s.display();
} }
