 public class PalidromeCheck
 {
	 public static void main(String[] args){
	int num = 121,temp = num,reverse=0;
	
	while(num!=0)
	{
		int add = num%10;
		reverse = reverse*10 + add;
		num/=10;
	}
	
	if(temp == reverse)
	{
	System.out.println("palidrom");
	}else
	{
		System.out.println("not a palidrom");
	}
	 }
 }