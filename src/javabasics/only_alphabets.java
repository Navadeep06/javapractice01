package regular_expressions;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class only_alphabets {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[a-zA-Z]+");
		Matcher m=p.matcher(s);//searching pattern
		if(m.find()) {
			System.out.println("Number found: "+m.group());
			
		}

	}

}
