import java.util.Scanner;


public class FactorialIterative
{
	public static void main(String[] args)
	{
		int factorial = 1;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int num = sc.nextInt();
		
		for(int i =1; i<=num;i++)
		{
			if(num == 0)
			{
				factorial = 1;
			}else
			{
				factorial = factorial*i;
			}
			
		}
		
		System.out.println("Factorial of "+ num+" is " + factorial);
	}
}