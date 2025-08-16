import java.util.*;

public class Person
{
	public static void main(String args[]){
	String name;
	int age;
	
	Person(String n ,int a){name=n; age=a;}
	
	List<Person> people = Arrays.asList(new Person("Alice",20),new Person("Meenu",80),new Person("Ram",90));
	people.sort(comparator.comparingInt(p -> p.age));
	
	people.sort(comparator.comparing(p -> p.name));
	}
}