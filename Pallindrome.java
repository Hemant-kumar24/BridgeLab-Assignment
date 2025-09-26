package java_class_andObject;

public class Pallindrome {
	String text;

    
    Pallindrome(String t) {
        text = t;
    }

    boolean isPalindrome() {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return text.equalsIgnoreCase(reversed);
    }

    void displayResult() {
        if (isPalindrome()) {
            System.out.println(text + " is a palindrome.");
        } else {
            System.out.println(text + " is not a palindrome.");
        }
    }

    public static void main(String[] args) {
        Pallindrome p = new Pallindrome("naman");
        p.displayResult();
        Pallindrome p2 = new Pallindrome("abcdedcab");
        p2.displayResult();
    }
}
