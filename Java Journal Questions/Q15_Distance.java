import java.util.Scanner;
class Distance {
 int feet,inches; double cm;
 Distance(int feet,int inches){this.feet=feet;this.inches=inches;}
 void get_value(){Scanner sc=new Scanner(System.in); feet=sc.nextInt(); inches=sc.nextInt();}
 void show_distance(){System.out.println("Distance = "+feet+" feet "+inches+" inches");}
 void centi(){cm=(feet*12+inches)*2.54;}
 void display(){System.out.printf("Distance in Centimeter = %.2f cm%n",cm);}
}
public class Q15_Distance { public static void main(String[] args) {
Distance d1=new Distance(5,6), d2=new Distance(4,8); d1.show_distance(); d1.centi(); d1.display(); d2.show_distance(); d2.centi(); d2.display();
} }
