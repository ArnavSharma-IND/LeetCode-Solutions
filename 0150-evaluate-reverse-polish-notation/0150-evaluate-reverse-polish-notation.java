
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (isOperator(token)) {
                int op2 = stack.pop();
                int op1 = stack.pop();

                int result = evaluate(token, op1, op2);
                stack.push(result);
            }
            else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }

    public boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") ||
               token.equals("*") || token.equals("/");
    }

    public int evaluate(String token, int op1, int op2) {
        if (token.equals("+")) {
            return op1 + op2;
        }
        else if (token.equals("-")) {
            return op1 - op2;
        }
        else if (token.equals("/")) {
            return op1 / op2;
        }
        else {
            return op1 * op2;
        }
    }
}
