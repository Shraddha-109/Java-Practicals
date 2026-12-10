import java.util.Scanner;
class Largest {
 int arr[]=new int[5];
 void input(){ Scanner sc=new Scanner(System.in); System.out.println("Enter 5 elements:"); for(int i=0;i<5;i++) arr[i]=sc.nextInt(); }
 void calculate(){ int max=arr[0]; for(int i=1;i<5;i++) if(arr[i]>max) max=arr[i]; System.out.println("Largest element = "+max); }
}
public class Q08_Largest { public static void main(String[] args) {
Largest obj=new Largest(); obj.input(); obj.calculate();
} }
