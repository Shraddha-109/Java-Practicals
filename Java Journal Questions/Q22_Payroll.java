interface Payroll {void calculateSalary();void calculateTax();void calculateNetSalary();}
class PermanentEmployee implements Payroll {double salary=50000,tax; public void calculateSalary(){System.out.println("Salary = "+salary);} public void calculateTax(){tax=salary*0.1;System.out.println("Tax = "+tax);} public void calculateNetSalary(){System.out.println("Net Salary = "+(salary-tax));}}
class ContractEmployee implements Payroll {double salary=30000,tax; public void calculateSalary(){System.out.println("Salary = "+salary);} public void calculateTax(){tax=salary*0.05;System.out.println("Tax = "+tax);} public void calculateNetSalary(){System.out.println("Net Salary = "+(salary-tax));}}
class PartTimeEmployee implements Payroll {double salary=15000,tax; public void calculateSalary(){System.out.println("Salary = "+salary);} public void calculateTax(){tax=salary*0.02;System.out.println("Tax = "+tax);} public void calculateNetSalary(){System.out.println("Net Salary = "+(salary-tax));}}
public class Q22_Payroll { public static void main(String[] args) {
Payroll p;
System.out.println("Permanent Employee:"); p=new PermanentEmployee(); p.calculateSalary(); p.calculateTax(); p.calculateNetSalary();
System.out.println("Contract Employee:"); p=new ContractEmployee(); p.calculateSalary(); p.calculateTax(); p.calculateNetSalary();
System.out.println("Part Time Employee:"); p=new PartTimeEmployee(); p.calculateSalary(); p.calculateTax(); p.calculateNetSalary();

} }
