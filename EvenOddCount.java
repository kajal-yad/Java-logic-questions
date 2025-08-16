import java.util.*;


public class EvenOddCount
{
	public static void main(String[] args)
	{
		int[] arr = {1,2,3,5,6,8,9};
		List<Integer> even = new ArrayList<>(),odd = new ArrayList<>();
		
		for(int num : arr)
		{
			if(num%2 == 0)even.add(num);
			else odd.add(num);
		}
		System.out.println("Even :" + even);
		System.out.println("Odd :"+odd);
		
		
		
	}
}