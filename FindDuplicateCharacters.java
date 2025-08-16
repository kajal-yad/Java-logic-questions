import java.util.HashSet;

public class FindDuplicateCharacters
{
	public static void main(String args[])
	{
		String str = "programming";
		
		str = str.toLowerCase();
		
		HashSet<Character> seen = new HashSet<>();
		HashSet<Character> duplicates = new HashSet<>();
		
		for(char ch : str.toCharArray())
		{
			if(seen.contains(ch)){
				duplicates.add(ch);
			}else
			{
				seen.add(ch);
			}
		}
		System.out.println("Duplicate characters: " + duplicates);
	}
}