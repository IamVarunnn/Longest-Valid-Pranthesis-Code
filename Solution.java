import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {

    public int longestValidParentheses(String s) {

        Deque<Integer> stack = new ArrayDeque<>();

        // Sentinel index to handle the first valid substring
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                // Store the index of '('
                stack.push(i);
            } else {

                // Match the current ')' with the most recent '('
                stack.pop();

                if (stack.isEmpty()) {
                    // Unmatched ')', set a new starting point
                    stack.push(i);
                } else {
                    // Calculate the length of the current valid substring
                    int currentLength = i - stack.peek();
                    maxLength = Math.max(maxLength, currentLength);
                }
            }
        }

        return maxLength;
    }
}