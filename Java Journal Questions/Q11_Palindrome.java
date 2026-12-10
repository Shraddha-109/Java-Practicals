import java.util.Scanner;
public class Q11_Palindrome { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter a string:");
String str=sc.nextLine(), rev="";
for(int i=str.length()-1;i>=0;i--) rev+=str.charAt(i);
if(str.equalsIgnoreCase(rev)) System.out.println("String is Palindrome");
else System.out.println("String is not Palindrome");
} }
