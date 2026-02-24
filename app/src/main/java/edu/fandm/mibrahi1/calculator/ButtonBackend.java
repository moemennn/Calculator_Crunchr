package edu.fandm.mibrahi1.calculator;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

///  AI WAS USED A LOT IN THIS CLASS
/// I understand every single line of code here
/// It's all my own ideas
public class ButtonBackend implements View.OnClickListener {

    @Override
    public void onClick(View v) {

        View parent = (View) v.getRootView();

        TextView tv = parent.findViewById(R.id.screen);

        Button b = (Button) v;
        String input = b.getText().toString();
        String expr = tv.getText().toString();

//        I used AI to build the is Allowed function
//        I gave ChatGPT the conditions on which to return false
        if (isAllowed(expr, input)) {
            tv.append(input);
        } else {
            Toast.makeText(
                    v.getContext(),
                    "Invalid character",
                    android.widget.Toast.LENGTH_SHORT
            ).show();
        }
    }

    private boolean isAllowed(String expr, String input) {

        char last;
        if (expr.isEmpty()) {
            last = '\0';
        } else {
            last = expr.charAt(expr.length() - 1);
        }

        // Check if I am allowed to open a bracket
        if (input.equals("(")) {
            if (isDigit(last)) {
                return false;
            }
            if (last == ')') {
                return false;
            }
            return true;
        }

        // Check if I am allowed to close a bracket by counting how many I have opened
        if (input.equals(")")) {
            int openCount = countChar(expr, '(');
            int closeCount = countChar(expr, ')');
            if (openCount <= closeCount) {
                return false;
            }

            if (expr.length() == 0) {
                return false;
            }

            if (isOperator(last)) {
                return false;
            }
            if (last == '(') {
                return false;
            }

            return true;
        }

        if (isOperatorString(input)) {
            // This does not allow negative numbers
            if (expr.length() == 0) {
                return false;
            }

            // no double operators
            if (isOperator(last)) {
                return false;
            }

            if (last == '(') {
                return false;
            }

            return true;
        }

        if (input.equals(".")) {
            if (expr.length() == 0) {
                return false;
            }

            if (last == ')') {
                return false;
            }

            if (currentNumberHasDecimal(expr)) {
                return false;
            }

            return true;
        }

        if (isDigitString(input)) {
            if (last == ')') {
                return false;
            }
            return true;
        }

        return false;


    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private boolean isOperatorString(String s) {
        return s.length() == 1 && isOperator(s.charAt(0));
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean isDigitString(String s) {
        return s.length() == 1 && isDigit(s.charAt(0));
    }

    private int countChar(String s, char target) {
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) cnt++;
        }
        return cnt;
    }

    // Looks at the current number token (since last operator or '(')
    // and checks if it already contains a '.'
    // AI was also used to build this
    private boolean currentNumberHasDecimal(String expr) {
        int i = expr.length() - 1;
        while (i >= 0) {
            char c = expr.charAt(i);
            if (c == '.') return true;
            if (isOperator(c) || c == '(' || c == ')') break;
            i--;
        }
        return false;
    }



}