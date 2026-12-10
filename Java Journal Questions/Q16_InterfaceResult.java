interface CalculateResult {void calculateTotal(); void calculatePercentage(); void calculateGrade();}
class Student implements CalculateResult {
 int m1,m2,m3,total; double percentage; String grade;
 Student(int m1,int m2,int m3){this.m1=m1;this.m2=m2;this.m3=m3;}
 public void calculateTotal(){total=m1+m2+m3;}
 public void calculatePercentage(){percentage=total/3.0;}
 public void calculateGrade(){if(percentage>=75) grade="A"; else if(percentage>=60) grade="B"; else if(percentage>=40) grade="C"; else grade="Fail";}
 void display(){System.out.println("Total Marks = "+total);System.out.println("Percentage = "+percentage+"%");System.out.println("Grade = "+grade);}
}
public class Q16_InterfaceResult { public static void main(String[] args) {
Student s=new Student(80,75,85); s.calculateTotal(); s.calculatePercentage(); s.calculateGrade(); s.display();
} }
