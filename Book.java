import java.util.Scanner;

public class Book {
	Scanner sc=new Scanner(System.in);
	int bookid;
	String bookname;
	String author;
	int total;
    public static void main(String[] args) 
	{
		Book obj=new Book();
		System.out.print("BookID: ");
		obj.bookid=obj.sc.nextInt();
		System.out.print("BookName: ");
		obj.bookname=obj.sc.next();
		System.out.print("Author: ");
		obj.author=obj.sc.next();
		System.out.print("Total copies: ");
		obj.total=obj.sc.nextInt();
		while(true)
	   {
		System.out.println("1. Borrow\n2. Return\n3. view details");
		System.out.print("Enter your choice: ");
		int choice=obj.sc.nextInt();
		if(choice==1)
		{
			obj.Borrow();
			break;
			
		}
		else if(choice==2)
		{
			obj.Return();
			break;
		}
		else if(choice==3)
		{
			obj.viewdetails();
			break;
		}
		else
		{
			System.out.println("Invalid input");
		}
	  }
	}
    void Borrow()
    {
    	System.out.println();
    	System.out.println("----- Borrow the book -----");
    	System.out.println("How many copies do you want? ");
    	int copies=sc.nextInt();
    	System.out.println("Your "+copies+" copies are borrowed succesfully");
    	total=total-copies;
    	System.out.println("Remaining Copies: "+total);
    }
    void Return()
    {
    	System.out.println();
    	System.out.println("----- Return the book -----");
    	System.out.print("Enter number of copies to return: ");
    	int back=sc.nextInt();
    	System.out.println("Your book as submitted successfully!");
    	System.out.println("Total books are: "+(total+back));
    }
    void viewdetails()
    {
    	System.out.println();
    	System.out.println("----- view details -----");
    	System.out.println("Bookid: "+bookid);
    	System.out.println("BookName: "+bookname);
    	System.out.println("Author: "+author);
    	System.out.print("Total copies: "+total);
    	
    }

}
