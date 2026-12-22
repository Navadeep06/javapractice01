package string;

public class Alphabet_splchars_num_count {

	public static void main(String[] args) {
		String s="HelloWorld";
		int alpha = 0;
		int splchar=0;
		int num=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch >= 'A' && ch <= 'Z' ||
		               ch >= 'a' && ch <= 'z') {

		                alpha++;

		            }
		            else if(ch >= '0' && ch <= '9') {

		                num++;

		            }
		            else {

		                splchar++;

		            }
		        }

		        System.out.println("Alphabets = " + alpha);
		        System.out.println("Numbers = " + num);
		        System.out.println("Special Characters = " + splchar);

	}

}
