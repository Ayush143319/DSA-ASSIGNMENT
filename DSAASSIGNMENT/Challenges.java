/**
 * Solutions to the additional challenge questions, built on our own Stack.
 */
public class Challenges {

    /** 1. Reverse a string using a Stack. */
    public static String reverseString(String s) {
        Stack stack = new Stack();
        for (int i = 0; i < s.length(); i++) stack.pushQuiet(s.charAt(i));
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) sb.append((char) stack.popQuiet());
        return sb.toString();
    }

    /** 2. Palindrome check using a Stack (ignores case, spaces and punctuation). */
    public static boolean isPalindrome(String s) {
        StringBuilder clean = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) clean.append(Character.toLowerCase(c));
        }
        Stack stack = new Stack();
        for (int i = 0; i < clean.length(); i++) stack.pushQuiet(clean.charAt(i));
        // Popping gives the characters in reverse; compare with the original order.
        for (int i = 0; i < clean.length(); i++) {
            if ((char) stack.popQuiet() != clean.charAt(i)) return false;
        }
        return true;
    }

    /**
     * 3. Reverse the elements of a Stack using other stacks (in place).
     * s -> a reverses order, a -> b restores it, b -> s reverses it again.
     * Net effect: s is reversed.
     */
    public static void reverseStack(Stack s) {
        Stack a = new Stack();
        Stack b = new Stack();
        while (!s.isEmpty()) a.pushQuiet(s.popQuiet());
        while (!a.isEmpty()) b.pushQuiet(a.popQuiet());
        while (!b.isEmpty()) s.pushQuiet(b.popQuiet());
    }

    /** 4. Middle element of a Stack (slow/fast pointers on the linked list). */
    public static int middle(Stack s) {
        return s.findMiddle();
    }
}
