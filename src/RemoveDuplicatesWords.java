import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesWords {
	public static void main(String[] args) {
		List<String> words=Arrays.asList("Pune", "Mumbai", "Delhi", "Pune", "Nagpur", "Mumbai", "Latur");
		List<String> removeDuplicateslistCity=words.stream()
				.distinct()
				.collect(Collectors.toList());
		System.out.println(removeDuplicateslistCity);
	}

	

}
