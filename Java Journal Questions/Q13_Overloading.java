class Swap {
 void swap(int a,int b){ int temp=a; a=b; b=temp; System.out.println("After swapping Integers: "+a+" "+b); }
 void swap(float a,float b){ float temp=a; a=b; b=temp; System.out.println("After swapping Float: "+a+" "+b); }
 void swap(char a,char b){ char temp=a; a=b; b=temp; System.out.println("After swapping Characters: "+a+" "+b); }
}
public class Q13_Overloading { public static void main(String[] args) {
Swap s=new Swap(); s.swap(10,20); s.swap(10.5f,20.5f); s.swap('A','B');
} }
