package regular_expressions;
import java.util.*;
public class firstANDlat_uppercase {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Word :");
		String s=sc.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(i==0 || i==s.length()-1) {
				result=result+Character.toUpperCase(ch);
			}else {
				result=result+ch;
			}
		}
		System.out.println("Result:"+result);

	}

}
