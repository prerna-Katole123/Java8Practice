//Q5. Maximum Number
//Find maximum number from list using streams.
//Input:
//[45, 12, 78, 34, 90]

import java.util.Arrays;
import java.util.List;

public class Example5 {
public static void main(String[] args) {
	List<Integer> l=Arrays.asList(45,12,78,34,90);
	int max=l.stream().max(Integer::compareTo).get();
	System.out.println(max);
}
}
