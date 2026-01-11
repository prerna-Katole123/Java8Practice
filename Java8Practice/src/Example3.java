//Q3. Count Strings Starting With 'A'
//Count how many strings start with letter 'A'.
//Input:
//["Amit", "Ravi", "Anita", "Kiran", "Ajay"]
import java.util.Arrays;
import java.util.List;

public class Example3 {
public static void main(String[] args) {
	List<String> l=Arrays.asList("Amit","Ravi","Anita","Kiran","Ajay");
	long fl=l.stream().filter(n->n.startsWith("A")).count();
	System.out.println(fl);
}
}
