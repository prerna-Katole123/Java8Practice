//Q2. Uppercase Names
//Convert all names to uppercase.
//Input:
//["ram", "sham", "rita"]

import java.util.Arrays;
import java.util.List;

public class Example2 {
public static void main(String[] args) {
	List<String> l=Arrays.asList("ram","sham","rita");
	List<String> fl=l.stream().map(s->s.toUpperCase()).toList();
	System.out.println(fl);
}
}
