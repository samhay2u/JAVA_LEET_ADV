import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        ValidParentheses vp = new ValidParentheses();
        boolean result = vp.isValid("()[]{}");
        System.out.println("LeetCode #20 valid Parentheses Resuklt: " + result);
    }
}