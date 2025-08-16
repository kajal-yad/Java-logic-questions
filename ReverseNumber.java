  public class ReverseNumber
  {
	public static void main(String[] args)
	{
		int num = 5287,reverse = 0;
		System.out.println("Number :"+num);
		while (num!=0){
			int add = num%10;
			reverse = reverse*10+add;
			num/=10;
		}
		System.out.println(reverse);
	}
  }