public class ReverseNumberTwo

{
	public static void main(String args[])
	{
		int num = 1234;
		int reverse = 0;
		
		while(num!=0){int add = num%10;
		reverse = reverse*10 + add;
		num/=10;
		}
		System.out.println("Reverse :"+reverse);
	}
}