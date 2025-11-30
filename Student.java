import java.util.Scanner;
class Main
{
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    student s1=new student();
    System.out.print("Enter student name: ");
    s1.name=sc.next();
    System.out.print("Enter student ID: ");
    s1.ID=sc.nextInt();
    System.out.print("Enter student grade: ");
    s1.Grade=sc.next();
    System.out.println();
    System.out.println("Name: "+s1.name+"\nID: "+s1.ID+"\nGrade: "+s1.Grade);

  }
}
class student
{
    
   
   String name;
   int ID;
   String Grade;
}
    
   