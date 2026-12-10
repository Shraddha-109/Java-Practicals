import java.util.Scanner;
class Circle {
 final double pi=3.14; double r,a;
 void cal_area(){Scanner sc=new Scanner(System.in); System.out.println("Enter radius:"); r=sc.nextDouble(); a=pi*r*r;}
 void display(){System.out.println("Area of Circle = "+a);}
}
public class Q10_Circle { public static void main(String[] args) {
Circle c=new Circle(); c.cal_area(); c.display();
} }
