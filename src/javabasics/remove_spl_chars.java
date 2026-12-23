package regular_expressions;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class remove_spl_chars {

	public static void main(String[] args) {
		String s="Hello@123#java";
		String result=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(result);
		

	}

}
