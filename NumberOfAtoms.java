import java.util.*;

class NumberOfAtoms {
    public String countOfAtoms(String formula) {
        Stack<Map<String, Integer>> stack = new Stack<>();
        stack.push(new HashMap<>());

        int i = 0;

        while (i < formula.length()) {
            char ch = formula.charAt(i);

            if (ch == '(') {
                stack.push(new HashMap<>());
                i++;
            }
            else if (ch == ')') {
                Map<String, Integer> inner = stack.pop();
                i++;

                int multiplier = 0;

                while (i < formula.length() && Character.isDigit(formula.charAt(i))) {
                    multiplier = multiplier * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (multiplier == 0)
                    multiplier = 1;

                for (String atom : inner.keySet()) {
                    stack.peek().put(atom,
                        stack.peek().getOrDefault(atom, 0) + inner.get(atom) * multiplier);
                }
            }
            else {
                String atom = "";
                atom += formula.charAt(i);
                i++;

                while (i < formula.length() && Character.isLowerCase(formula.charAt(i))) {
                    atom += formula.charAt(i);
                    i++;
                }

                int count = 0;

                while (i < formula.length() && Character.isDigit(formula.charAt(i))) {
                    count = count * 10 + (formula.charAt(i) - '0');
                    i++;
                }

                if (count == 0)
                    count = 1;

                stack.peek().put(atom, stack.peek().getOrDefault(atom, 0) + count);
            }
        }

        Map<String, Integer> result = new TreeMap<>(stack.pop());

        StringBuilder ans = new StringBuilder();

        for (String atom : result.keySet()) {
            ans.append(atom);

            if (result.get(atom) > 1) {
                ans.append(result.get(atom));
            }
        }

        return ans.toString();
    }
}