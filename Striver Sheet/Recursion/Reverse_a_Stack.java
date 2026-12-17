import java.util.Scanner;
import java.util.Stack;

class Solution {

    //In-place reversing of Stack

    public void reverseStack(Stack<Integer> st) {
        int len = st.size();
        if (len <= 1) return; // Nothing to reverse

        for (int index_to_changed = 0; index_to_changed < len - 1; index_to_changed++) {
            int peak_value = st.pop();
            reverse(st, index_to_changed, peak_value);
        }
    }

    public void reverse(Stack<Integer> st, int index_to_changed, int peak_value) {
        if (index_to_changed == st.size()) {
            st.push(peak_value);
            return;
        }

        int removed = st.pop();
        reverse(st, index_to_changed, peak_value);
        st.push(removed);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " elements (bottom to top):");
        for (int i = 0; i < n; i++) {
            st.push(sc.nextInt());
        }

        System.out.println("Original Stack: " + st);

        Solution sol = new Solution();
        sol.reverseStack(st);

        System.out.println("Reversed Stack: " + st);

        sc.close();
    }
}