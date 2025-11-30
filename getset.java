import java.util.Scanner;

public class getset {
	private String name;
	private int age;
	String getname()
	{
		return name;
	}
	int getage()
	{
		return age;
	}
	void setname(String name)
	{
		this.name=name;
	}
	void setage(int age)
	{
		this.age=age;
	}

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		getset g=new getset();
		getset s=new getset();
		System.out.print("Enter student name: ");
		String name=sc.nextLine();
		g.setname(name);
		System.out.print("Enter student age: ");
		int age=sc.nextInt();
		s.setage(age);
		System.out.println(g.getname()+ " - " +s.getage());
		
	}
    
}
