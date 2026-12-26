package string;

public class String_buffer {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("java"); 
		sb.append("programming");
		sb.insert(4,"language");
		System.out.println(sb);

	}

}
