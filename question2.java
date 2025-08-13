package assessment5;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class question2 {

	public static void main(String[] args) {
		 // Create a list of strings
        List<String> listStrings = Arrays.asList("abc", "", "bc", "efg", "abcd", "", "jkl");

        // Create a non-empty list using stream filter
        List<String> nonEmptyList = listStrings.stream()
        		.filter(s -> !s.isEmpty())  //filter a value is not empty
        		.collect(Collectors.toList());  //collect to list

        // Print the non-empty list
        System.out.println("Non-empty list: " + nonEmptyList);
	}

}
