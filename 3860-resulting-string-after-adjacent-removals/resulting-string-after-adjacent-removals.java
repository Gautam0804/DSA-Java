class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (stack.length() == 0) {
                stack.append(ch);
            } else {
                char top = stack.charAt(stack.length() - 1);

                if (Math.abs(top - ch) == 1 || Math.abs(top - ch) == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                } else {
                    stack.append(ch);
                }
            }
        }

        return stack.toString();
    }
}