import java.util.Scanner;

public class FibonacciSeries
{
	public static void main(String[] args)
	{
		int num = 8;
		int a = 0; int b= 1;
		System.out.print("FibonacciSeries: "+a+", "+"b ");
		for(int i = 2;i<num;i++)
		{
			int c = a+b;
			System.out.print(", "+c);
			a=b;
			b=c;
		}
	}
}