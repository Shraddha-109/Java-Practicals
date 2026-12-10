import java.io.*;
import java.util.*;
class Employee {int id;String name,department;double salary;Employee(int id,String name,String department,double salary){this.id=id;this.name=name;this.department=department;this.salary=salary;}}
public class Q25_EmployeeFile { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
try {System.out.println("Enter Employee ID:");int id=sc.nextInt();sc.nextLine();System.out.println("Enter Employee Name:");String name=sc.nextLine();System.out.println("Enter Department:");String dept=sc.nextLine();System.out.println("Enter Salary:");double salary=sc.nextDouble();Employee e=new Employee(id,name,dept,salary);
String data=e.id+"\n"+e.name+"\n"+e.department+"\n"+e.salary+"\n";
FileOutputStream fout=new FileOutputStream("Employee.txt");fout.write(data.getBytes());fout.close();System.out.println("Employee Data Stored Successfully");
FileInputStream fin=new FileInputStream("Employee.txt");System.out.println("Employee Details:");int ch;while((ch=fin.read())!=-1) System.out.print((char)ch);fin.close();}
catch(FileNotFoundException e){System.out.println("File Not Found");}
catch(IOException e){System.out.println("File Handling Error");}
catch(InputMismatchException e){System.out.println("Invalid Input");}
} }
