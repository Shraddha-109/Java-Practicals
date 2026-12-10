import java.util.Scanner;
class NoBallException extends Exception {NoBallException(String msg){super(msg);}}
public class Q17_NoBall { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int total=0;
for(int i=1;i<=6;i++){
 System.out.println("Enter runs for ball "+i+":"); int runs=sc.nextInt();
 try {if(runs==-1) throw new NoBallException("No Ball! Extra 1 run added."); total+=runs;}
 catch(NoBallException e){System.out.println(e.getMessage());total++;i--;}
}
System.out.println("Total runs scored = "+total);
} }
