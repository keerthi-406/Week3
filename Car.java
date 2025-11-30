import java.util.Scanner;

public class Car {
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		
		Car obj=new Car();
		Behaviour obj1=new Behaviour();
		obj.properties();
		System.out.println("Which behaviour do you want: ");
		String beh=obj.sc.next();
		switch(beh)
		{
		  case "start"         : obj1.start();
		  				          break;
		  case "accelerate"    :obj1.accelerate();
		  						break;
		  case "left"    	   : obj1.turnleft();
		  						 break;
		  case "right" 		   : obj1.turnright();
		  						 break;
		  case "brake"         :obj1.Brake();
		  						break;
		  case "stop"  		   :obj1.stop();
		  						break;
		}

	}
	void properties()
	{
		System.out.print("Enter car Name: ");
		String name=sc.next();
		System.out.print("Enter car Model: ");
		String model=sc.next();
		System.out.print("Enter car price: ");
		int cost=sc.nextInt();
		System.out.print("Enter car Speed(current speed): ");
		double speed=sc.nextDouble();	
	}

}
class Behaviour
{
	
	void start()
	{
		System.out.println("Car is started!");
	}
	void accelerate()
	{
		System.out.println("Car is going more speed!");
	}
	void turnleft()
	{
		System.out.println("Car is going to turn left!");
	}
	void turnright()
	{
		System.out.println("Car is going to turn right!");
	}
	void Brake()
	{
		System.out.println("Car is going slow/stop!");
	}
	void stop()
	{
		System.out.println("Car has been stopped");
	}
}
