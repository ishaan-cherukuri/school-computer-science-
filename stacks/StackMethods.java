import java.util.Stack;
import java.util.ArrayList;

public class StackMethods {

    // Converts the int n to a String representation of its binary equivalence	
    public static String convertToBinary(int n) {
        Stack<Integer> res = new Stack<>();

        if (n == 0) {
            return "0";
        }

        while (n > 0) {
            res.push(n % 2);
            n = n / 2;
        }

        StringBuilder binary = new StringBuilder();
        while (!res.isEmpty()) {
            binary.append(res.pop());
        }

        return binary.toString();
    }	


    // return a new stack with the reverse order of the original stack.  
    // Empty the original stack
    public static Stack<String> reverse(Stack<String> x) {
        Stack<String> res = new Stack<String>();
        while (!x.empty()) {
            res.push(x.pop());
        }
        return res;
    }


    // put stack y on top of stack x.  Keep the original order of the stacks
    public static Stack<String> combine(Stack<String> x, Stack<String> y) {
        Stack<String> res = new Stack<String>();

        // First move all of y, then all of x, into a temp stack
        while (!y.empty()) {
            res.push(y.pop());
        }
        while (!x.empty()) {
            res.push(x.pop());
        }

        // Reverse that temp stack so the order of both original stacks is preserved
        Stack<String> z = new Stack<String>();
        while (!res.empty()) {
            z.push(res.pop());
        }

        return z;
    }


    // alternate elements from the top of the stacks.
    // remember that the two stacks may be of different size
    public static Stack<String> alternate(Stack<String> x, Stack<String> y) {
        Stack<String> res = new Stack<String>();

        while (!x.empty() || !y.empty()) {
            if (!x.empty()) {
                res.push(x.pop());
            }
            if (!y.empty()) {
                res.push(y.pop());
            }
        }

        // At this point, res contains the alternated elements, and x and y are empty.
        return res;
    }


    // remove alternating elements starting with the top
    public static Stack<String> removeEveryOther(Stack<String> one) {
        boolean remove = false;
        Stack<String> res = new Stack<String>();

        // Process from top to bottom, skipping every other element
        while (!one.empty()) {
            if (remove) {
                // keep this one
                res.push(one.pop());
                remove = false;
            } else {
                // discard this one
                one.pop();
                remove = true;
            }
        }

        // res now has the kept elements in reverse order; fix that
        Stack<String> x = new Stack<String>();
        while (!res.empty()) {
            x.push(res.pop());
        }

        return x;
    }


    // calculate the average of a stack of ints
    public static double getAverage(Stack<Integer> one) {
        if (one.isEmpty()) {
            // define average of an empty stack as 0.0 (avoids NaN)
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;

        while (!one.empty()) {
            sum += one.pop();
            count++;
        }

        return sum / count;
    }


    // determines if a stack is in alphabetical order smallest to greatest from top of stack
    public static boolean isAlphabetical(Stack<String> one) {
        String prev = null;

        while (!one.empty()) {
            String curr = one.pop();
            if (prev != null && curr.compareTo(prev) < 0) {
                return false;
            }
            prev = curr;
        }

        return true;
    }


    // determines if a stack is a palindrome 
    public static boolean isPalindrome(Stack<String> one) {
        ArrayList<String> elements = new ArrayList<>();

        while (!one.empty()) {
            elements.add(one.pop()); // elements[0] is original top
        }

        int left = 0;
        int right = elements.size() - 1;

        while (left < right) {
            String a = elements.get(left);
            String b = elements.get(right);

            if (a == null ? b != null : !a.equals(b)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }	
}
