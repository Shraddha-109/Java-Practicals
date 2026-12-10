import java.io.*;
import java.util.Scanner;
public class Q18_FileOccurrences { public static void main(String[] args) throws IOException {
Scanner sc = new Scanner(System.in);
System.out.println("Enter string to search:"); String str=sc.nextLine();
if(str.isEmpty()) return;
BufferedReader br=new BufferedReader(new FileReader("Myfile.txt"));
String line; int count=0;
while((line=br.readLine())!=null){int index=0;while((index=line.indexOf(str,index))!=-1){count++;index+=str.length();}}
br.close(); System.out.println("Total occurrences = "+count);
} }
