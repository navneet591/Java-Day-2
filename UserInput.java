import java.util.Scanner;

public class UserInput
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your name:");
		String name=sc.nextLine();
		System.out.print("Enter your course:");
		String course=sc.nextLine();
		System.out.println("My name is "+name);
		System.out.println("I am enrolled in course "+course);
		sc.close();
	}
}
