//Q4. Square and Filter
//Square each number and print only values greater than 50.
//Input:
//[3, 5, 7, 9]

import java.util.Arrays;
import java.util.List;

public class Example4 {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(3, 5, 7, 9);
		List<Integer> fl = l.stream().map(n -> n * n).filter(n -> n > 50).toList();
		System.out.println(fl);
	}
}
