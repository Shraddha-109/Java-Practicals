import java.util.*;
class Student {int rollno; String name; double marks; Student(int r,String n,double m){rollno=r;name=n;marks=m;} void display(){System.out.println("Roll No: "+rollno+"\nName: "+name+"\nMarks: "+marks);}}
public class Q21_ArrayList { public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
ArrayList<Student> list=new ArrayList<>(); int choice;
do {
 System.out.println("1. Add Student\n2. Search Student\n3. Update Student\n4. Delete Student\n5. Display Students\n6. Exit\nEnter your choice:"); choice=sc.nextInt();
 switch(choice){
 case 1: System.out.println("Enter Roll No:"); int r=sc.nextInt();sc.nextLine();System.out.println("Enter Name:");String n=sc.nextLine();System.out.println("Enter Marks:");list.add(new Student(r,n,sc.nextDouble()));System.out.println("Student Added Successfully");break;
 case 2: case 3: case 4:
 System.out.println("Enter Roll No:");int key=sc.nextInt();Student found=null;
 for(Student s:list) if(s.rollno==key){found=s;break;}
 if(found==null) System.out.println("Student Not Found");
 else if(choice==2) found.display();
 else if(choice==3){sc.nextLine();System.out.println("Enter New Name:");found.name=sc.nextLine();System.out.println("Enter New Marks:");found.marks=sc.nextDouble();System.out.println("Student Updated Successfully");}
 else {list.remove(found);System.out.println("Student Deleted Successfully");}break;
 case 5: for(Student s:list) s.display();break;
 case 6: System.out.println("Exiting...");break;
 default: System.out.println("Invalid Choice");
 }
}while(choice!=6);
} }
