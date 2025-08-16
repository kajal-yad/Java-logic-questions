import java.util.*;

public class MaxMin
{
	public static void main(String args[])
	{
		List<Integer> list = Arrays.asList(10,54,56,78,74);
		int max = Collections.max(list);
		int min = Collections.min(list);
		
		System.out.println("Max: "+max+", Min: "+min);
	}
}