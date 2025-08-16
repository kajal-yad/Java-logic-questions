public class MaxIntArray
{
	public static void main(String[] args)
	{
		int[] arr = {22,45,34,57,86,84};
		int max = arr[0];
		for(int num:arr)
		{
			if(num>max)
			max = num;
			
		}
		
		System.out.println("Max: "+max);
	
	}
	
} 