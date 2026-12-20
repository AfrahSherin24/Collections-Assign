package FirstProgram;

import java.util.Stack;

public class Stack1{
    public static void main(String[] args) {
        Stack<String> s = new Stack<>();
        s.push("Type A");
        s.push("Type B");
        s.push("Type C");
        System.out.println(s);
        System.out.println(s.pop());
        System.out.println(s);
    }
}
