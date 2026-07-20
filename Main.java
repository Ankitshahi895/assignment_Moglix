import java.util.Stack;

class Main{
  public static void main(String[] args) {
    String s = ")()())";
    System.out.println(validParanthesis(s));
  }
  public static int validParanthesis(String s) {
    Stack<Integer> stack = new Stack<>();
    stack.push(-1);
    int maxi = 0;
    for(int i = 0; i < s.length(); i++) {
      if(s.charAt(i) == '(') {
        stack.push(i);
      } else {
        stack.pop();
        if(stack.isEmpty()) {
          stack.push(i);
        } else {
          maxi = Math.max(maxi, i - stack.peek());
        }
      }
    }
    return maxi;
  }
}