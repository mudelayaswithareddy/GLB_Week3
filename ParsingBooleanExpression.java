import java.util.Stack;

class ParsingBooleanExpression {
    public boolean parseBoolExpr(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char ch : expression.toCharArray()) {
            if (ch == 't' || ch == 'f' || ch == '!' || ch == '&' || ch == '|') {
                stack.push(ch);
            }
            else if (ch == ')') {
                int trueCount = 0;
                int falseCount = 0;

                while (stack.peek() != '!' && stack.peek() != '&' && stack.peek() != '|') {
                    char value = stack.pop();

                    if (value == 't')
                        trueCount++;
                    else
                        falseCount++;
                }

                char op = stack.pop();
                boolean result;

                if (op == '!') {
                    result = (falseCount == 1);
                }
                else if (op == '&') {
                    result = (falseCount == 0);
                }
                else {
                    result = (trueCount > 0);
                }

                stack.push(result ? 't' : 'f');
            }
        }

        return stack.pop() == 't';
    }
}