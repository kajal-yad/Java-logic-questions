public class MaxInt
{
	public static void main(String args[])
	{
		int arr[] = {12,344,24,543,957,98};
		int maxnum = arr[0];
		for(int num : arr)
		{
			if(num>maxnum)
			{
				maxnum = num;
			}
		}
		System.out.println("Maximun :"+maxnum);
	}
}