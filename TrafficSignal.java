import java.util.Scanner;

public class TrafficSignal 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter traffic signal color:");
		String color=sc.nextLine();
		switch(color)
		{
		case "red":
			System.out.println("STOP! red signal is on.");
			break;
		case "yellow":
			System.out.println("READY! yellow signal is on.");
			break;
		case "green":
			System.out.println("GREEN! green signal is on.");
			break;
		default:
			System.out.println("SORRY! invalid color.");
			break;
		}
		sc.close();
	}

}
