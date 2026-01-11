//Q1. Even Numbers
//Given a list of integers, print only even numbers using streams.
//Input:
//[10, 15, 20, 25, 30, 33]

import java.util.Arrays;
import java.util.List;

public class Example1 {
	public static void main(String[] args) {
		List<Integer> l=Arrays.asList(10,15,20,25,30,35);
		List<Integer> fl=l.stream().filter(no->no%2==0).toList();
		System.out.println(fl);
	}

}
