public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {

        int n = s.length();

        // dp[i] stores the length of the longest valid
        // parentheses substring ending at index i.
        int[] dp = new int[n];

        // Stores the maximum valid parentheses length.
        int maxLength = 0;

        // Start from index 1 because we need to check
        // the previous character.
        for (int i = 1; i < n; i++) {

            // A valid parentheses substring must end with ')'.
            if (s.charAt(i) == ')') {

                // Case 1: Previous character is '('
                // Example: "()"
                if (s.charAt(i - 1) == '(') {

                    // Found a valid pair "()".
                    dp[i] = 2;

                    // Add the previous valid substring if it exists.
                    if (i >= 2) {
                        dp[i] = dp[i] + dp[i - 2];
                    }
                }

                // Case 2: Previous character is ')'
                // Example: "(())" or "()()"
                else {

                    // Find the position of the possible matching '('.
                    int j = i - dp[i - 1] - 1;

                    // Check whether a matching '(' exists.
                    if (j >= 0 && s.charAt(j) == '(') {

                        // Include the previous valid substring
                        // and the matching pair "()".
                        dp[i] = dp[i - 1] + 2;

                        // Add any valid substring before the matching '('.
                        if (j >= 1) {
                            dp[i] = dp[i] + dp[j - 1];
                        }
                    }
                }

                // Update the maximum valid parentheses length.
                maxLength = Math.max(maxLength, dp[i]);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        // Test cases
        String s1 = "(()";
        String s2 = ")()())";
        String s3 = "";
        String s4 = "()(())";

        System.out.println("Input: " + s1);
        System.out.println("Output: " + longestValidParentheses(s1));

        System.out.println();

        System.out.println("Input: " + s2);
        System.out.println("Output: " + longestValidParentheses(s2));

        System.out.println();

        System.out.println("Input: " + s3);
        System.out.println("Output: " + longestValidParentheses(s3));

        System.out.println();

        System.out.println("Input: " + s4);
        System.out.println("Output: " + longestValidParentheses(s4));
    }
}
