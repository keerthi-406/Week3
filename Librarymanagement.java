import java.util.Scanner;

public class Librarymanagement {
	Scanner sc=new Scanner(System.in);

	public static void main(String[] args) 
	{
		
		Librarymanagement obj=new Librarymanagement();
		Book b=new Book();
		Member m=new Member();
		obj.book(b);
		obj.member(m);
		System.out.println("\n---Book Details---\n");
		
		System.out.println("Bookid: "+b.getid()+"\nBookName: "+b.getname()+"\nBookAuthor: "+b.getauthor()+"\nBookCost: "+b.getcost());
		System.out.println("\n---Member Details---\n");
		System.out.println("MemberId: "+m.getid()+"\nMembername: "+m.getname()+"\nBorrowingBook: "+m.getborrowing());
		
	}
	void book(Book b)
	{
		System.out.println("Enter Book details: ");
		System.out.print("Bookid: ");
		int Bookid=sc.nextInt();
		System.out.print("BookName: ");
		sc.nextLine();
		String Bookname=sc.nextLine();
		System.out.print("BookAuthor: ");
		String BookAuthor=sc.nextLine();
		System.out.print("BookCost: ");
		int BookCost=sc.nextInt();
		b.setid(Bookid);
		b.setname(Bookname);
		b.setauthor(BookAuthor);
		b.setcost(BookCost);
	}
	void member(Member m)
	{
		System.out.println();
		System.out.println("Enter member detais: ");
		System.out.print("Member Name: ");
		sc.nextLine();
		String name=sc.nextLine();
		System.out.print("Member id: ");
		int id=sc.nextInt();
		System.out.println("Which book do you want to borrow? ");
		sc.nextLine();
		String borrowing=sc.next();
		m.setname(name);
		m.setmemid(id);
		m.setBorrowing(borrowing);
	}

}
class Book
{
	private int bookid;
	private String Bookname;
	private String author;
	private int cost;
	int getid()
	{
		return bookid;
	}
	String getname()
	{
		return Bookname;
	}
	String getauthor()
	{
		return author;
	}
	int getcost()
	{
		return cost;
	}
	void setid(int id)
	{
		this.bookid=id;
	}
	void setname(String name)
	{
		this.Bookname=name;
	}
	void setauthor(String author)
	{
		this.author=author;
	}
	void setcost(int cost)
	{
		this.cost=cost;
	}
}
class Member
{
	private String name;
	private int memid;
	private String Borrowing;
	String getname()
	{
		return name;
	}
	int getid()
	{
		return memid;
	}
	String getborrowing()
	{
		return Borrowing;
	}
	void setname(String name)
	{
		this.name=name;
	}
	void setmemid(int memid)
	{
		this.memid=memid;
	}
	void setBorrowing(String Borrowing)
	{
		this.Borrowing=Borrowing;
	}
}
