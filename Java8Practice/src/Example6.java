
//Q6. Sort Strings by Length
//Sort strings by length (ascending).
//Input:
//["Java", "SpringBoot", "API", "Microservices"]
import java.util.Arrays;
import java.util.List;
public class Example6 {
	public static void main(String[] args) {
		List<String> l=Arrays.asList("Java","Springboot","API","Microservices");
		List<String> fl=l.stream().sorted().toList();
		System.out.println(fl);
	}

}
