/**
 * Tests the linked-list Stack: the sample test case, edge cases and challenges.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("===== Sample Test Case =====");
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();                                  // 30 -> 20 -> 10
        System.out.println("peek: " + s.peek());      // 30
        s.pop();                                      // 30 removed
        s.display();                                  // 20 -> 10
        System.out.println("size: " + s.size());      // 2
        System.out.println("isEmpty: " + s.isEmpty());// false
        s.pop();                                      // 20 removed
        s.pop();                                      // 10 removed
        System.out.println("isEmpty: " + s.isEmpty());// true
        s.pop();                                      // Stack Underflow

        System.out.println("\n===== Edge Cases =====");
        Stack e = new Stack();
        e.peek();                                     // empty peek
        e.display();                                  // empty display
        System.out.println("size on empty: " + e.size());
        e.push(-5);                                   // negative value
        e.push(0);                                    // zero
        e.push(Integer.MAX_VALUE);                    // large value
        e.display();
        System.out.println("size: " + e.size());
        e.pop(); e.pop(); e.pop();
        e.pop();                                      // underflow again
        System.out.println("size after all pops: " + e.size());
        e.push(1);                                    // reuse after emptying
        e.display();
        System.out.println("single-element middle: " + e.findMiddle());

        System.out.println("\n===== Challenge 1: Reverse String =====");
        System.out.println("hello -> " + Challenges.reverseString("hello"));
        System.out.println("\"\"    -> \"" + Challenges.reverseString("") + "\"");

        System.out.println("\n===== Challenge 2: Palindrome =====");
        String[] words = {"madam", "racecar", "hello", "A man, a plan, a canal: Panama", "", "a"};
        for (String w : words)
            System.out.println("\"" + w + "\" -> " + Challenges.isPalindrome(w));

        System.out.println("\n===== Challenge 3: Reverse a Stack =====");
        Stack r = new Stack();
        for (int i = 1; i <= 5; i++) r.push(i);
        System.out.print("Before: "); r.display();
        Challenges.reverseStack(r);
        System.out.print("After:  "); r.display();

        System.out.println("\n===== Challenge 4: Middle Element =====");
        Stack m = new Stack();
        for (int i = 1; i <= 5; i++) m.push(i);
        m.display();
        System.out.println("Middle (odd size 5): " + Challenges.middle(m));   // 3
        m.push(6);
        m.display();
        System.out.println("Middle (even size 6): " + Challenges.middle(m));  // 3 (second middle from top)
    }
}
