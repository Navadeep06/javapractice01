package regular_expressions;
import java.util.regex.*;
public class convert_vowel_to_dollar {

	public static void main(String[] args) {
		String s="Hello";
		String result=s.replaceAll("[aeiouAEIOU]","\\$");
		System.out.println(result);

	}

}
