public class Q20_Generics {
 public static <T extends Comparable<T>> T findMaximum(T arr[]){T max=arr[0];for(int i=1;i<arr.length;i++) if(arr[i].compareTo(max)>0) max=arr[i];return max;}
 public static void main(String[] args){Integer a[]={10,20,5,40,30}; Double b[]={10.5,20.5,5.5,40.5,30.5}; String c[]={"Apple","Mango","Banana","Orange"};System.out.println("Maximum Integer = "+findMaximum(a));System.out.println("Maximum Float = "+findMaximum(b));System.out.println("Maximum String = "+findMaximum(c));}
}