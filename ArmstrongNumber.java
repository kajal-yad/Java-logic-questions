public class ArmstrongNumber
{
	public static void main(String args[])
	{
		int num = 153,original = num,result=0;
		
		while(num!=0)
		{
			int digit = num%10;
			result+=Math.pow(digit,3);
			num/=10;
		}
		if(result==original)
		{
			System.out.println(original+" is an ArmstrongNumber");
		}else{
			System.out.println(original +" is not an ArmstrongNumber");
		}
	}
}