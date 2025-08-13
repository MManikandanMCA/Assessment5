package assessment5;
import java.util.*;
import java.util.stream.Collectors;
public class Question3 {
public static void main(String args[]) {
	//list of student names
    List<String> students = Arrays.asList(
        "Annu", "Boomika", "Arun", "Dinesh", "Sriram",
        "Ram", "shiva", "Mani", "Vasuki", "Kandan"
    );
    //Filter students who names start with "A"
    List<String> gift = students.stream()
        .filter(name -> name.startsWith("A"))
        .collect(Collectors.toList());
    //  Print the result
    System.out.println("Students special gifts with started 'A':");
    gift.forEach(System.out::println);
}
}
