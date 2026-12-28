class Solution {

    private int index;
    public int evalRPN(String[] tokens) {
        this.index = tokens.length - 1;
        return evaluate(tokens);
    }

    private int evaluate(String[] tokens) {
        String token = tokens[index--];
        return switch (token) {

            case "+" -> {
                int right = evaluate(tokens);
                int left = evaluate(tokens);
                yield left + right;
            }

            case "-" -> {
                int right = evaluate(tokens);
                int left = evaluate(tokens);
                yield left - right;
            }

            case "*" -> {
                int right = evaluate(tokens);
                int left = evaluate(tokens);
                yield left * right;
            }

            case "/" -> {
                int right = evaluate(tokens);
                int left = evaluate(tokens);
                yield left / right;
            }
            
            default -> Integer.parseInt(token);
        };
    }
}