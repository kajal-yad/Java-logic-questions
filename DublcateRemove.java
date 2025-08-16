import java.util.*;

public class DublcateRemove
{
	public static void main(String args[])
	{
		List<Integer> list = Arrays.asList(4,5,7,7,8,8,9);
		Set<Integer> set = new HashSet<>(list);
		List<Integer> uniqueList = new ArrayList<>(set);
		
		System.out.println("uniqueList: "+uniqueList);
		
		Set<Integer> linkedSet = new LinkedHashSet<>(list);
		List<Integer> orderUniqueList = new ArrayList<>(linkedSet);
		System.out.println("orderUniqueList: "+orderUniqueList);
		
	}
}