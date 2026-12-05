class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (stack.isEmpty()) {
                stack.push(ch);
            } 
            else {
                char top = stack.peek();

                if (Math.abs(top - ch) == 1 ||
                    (top == 'a' && ch == 'z') ||
                    (top == 'z' && ch == 'a')) {
                    stack.pop();
                } 
                else {
                    stack.push(ch);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        return sb.reverse().toString();
    }
}