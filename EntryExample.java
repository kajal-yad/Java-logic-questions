import java.util.*;

public class EntryExample
{
	public static void main(String args[])
	{
		Map<String, Integer> map = new HashMap<>();
		map.put("apple",20);
		map.put("Banana",30);
		map.put("Mango",40);
		
		for(Map.Entry<String,Integer> entry : map.entrySet())
		{
			System.out.println("Key: "+entry.getKey()+", "+" Value: "+entry.getValue());
		}
	}
}