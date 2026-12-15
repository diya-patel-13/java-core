package collections;

class Stack {
    public static void main(String[] args) {
        java.util.Stack<Integer> st = new java.util.Stack<>();
        st.push(1);
        st.push(2);
        st.push(5);
        System.out.println(st.peek());
        st.pop();
        System.out.println(st);
    }
}