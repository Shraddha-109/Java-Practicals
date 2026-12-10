import java.util.Scanner;
class Employee { String name; double basicSalary; Employee(String name,double basicSalary){this.name=name;this.basicSalary=basicSalary;} }
class Manager extends Employee { double bonus; Manager(String name,double salary,double bonus){super(name,salary);this.bonus=bonus;} void display(){System.out.println("Employee Name = "+name);System.out.println("Basic Salary = "+basicSalary);System.out.println("Bonus = "+bonus);System.out.println("Total Salary = "+(basicSalary+bonus));} }
public class Q14_Inheritance { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter Employee Name:"); String name=sc.nextLine(); System.out.println("Enter Basic Salary:"); double salary=sc.nextDouble(); System.out.println("Enter Bonus:"); Manager m=new Manager(name,salary,sc.nextDouble()); m.display();
} }
