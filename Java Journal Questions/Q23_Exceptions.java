import java.util.Scanner;
public class Q23_Exceptions { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
try {System.out.println("Enter first number:"); int a=Integer.parseInt(sc.nextLine());System.out.println("Enter second number:");int b=Integer.parseInt(sc.nextLine());System.out.println("Division = "+a/b);int arr[]={10,20,30,40,50};System.out.println("Enter array index:");int i=Integer.parseInt(sc.nextLine());System.out.println("Array Element = "+arr[i]);}
catch(ArithmeticException e){System.out.println("Cannot divide by zero");}
catch(NumberFormatException e){System.out.println("Invalid number format");}
catch(ArrayIndexOutOfBoundsException e){System.out.println("Invalid array index");}
} }
