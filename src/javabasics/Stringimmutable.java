package string;

public class Stringimmutable {

	public static void main(String[] args) {
		String s="Hello";
		//s.concat("world"); //only creates new string(It doesn't update an already existing)
		//s=s.concat("world");//this updates
		//System.out.println(s);
        System.out.println(s.length()); //len of a string
        System.out.println(s.charAt(0)); //location of a char
        System.out.println(s.substring(3)); //remaining string from a index
        System.out.println(s.substring(0,3)); //(start,end-1)
        System.out.println(s.indexOf("e")); //to find position of a charecter
        String ss="java,python,c,sql";
        String arr[]=ss.split(","); //to split and store in string array
        for(int i=0; i<arr.length;i++) {
        	System.out.println(arr[i]);
        }
        
	}

}
