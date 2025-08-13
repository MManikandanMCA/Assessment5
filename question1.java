package assessment5;

import java.util.stream.Stream;

public class question1 {

	public static void main(String[] args) {
		Stream<String> names =Stream.of("abc","d","ef"); //create a stream in string format
		names.map(String::toUpperCase).forEach(System.out::println);  //convert to uppercase each element using map and print 
	}

}
