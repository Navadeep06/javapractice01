package string;

public class SumOfDigits_inString {

    public static void main(String[] args) {

        String s = "abc12de34fg5";

        int sum = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {

                sum += ch - '0';
            }
        }

        System.out.println(sum);
    }
}
