import java.util.Scanner;

public class Objects {

	Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{
	    
		Objects s1=new Objects();
		Objects s2=new Objects();
		Objects s3=new Objects();
		System.out.print("Name: ");
		String name=s1.sc.next();
		System.out.print("Age: ");
		int age=s2.sc.nextInt();
		System.out.print("Marks: ");
		int marks=s3.sc.nextInt();
		System.out.println();
		System.out.println("You entered inputs: ");
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("marks: "+marks);
	}

}
