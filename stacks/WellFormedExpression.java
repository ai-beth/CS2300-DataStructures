
public class WellFormedExpression {
    static boolean isWellFormed(String expr){
        // Return true if expr is well-formed
        // Return false false if not
        MyStack<Character> st1 = new MyStack<>();
        for(int i=0; i<expr.length(); i++){
            char c = expr.charAt(i);
            if(c=='(' || c=='{' || c=='[') // incorrect --> if(c == '(' || '{'
                st1.push(c);
//            if("({{".contains(c+""))
            else if(c==')' || c=='}' || c==']'){
                if(st1.peek() == null)
                    return false;
                char c2 = st1.pop();
                if( (c == ')' && c2 !='(') || (c == '}' && c2 !='{') || (c == ']' && c2 !='[') )
                    return false;
            }
        }
        // check if the stack is empty. true if so, false otherwise
        return st1.peek() == null;
    }
    public static void main(String[] args) {
        System.out.println(isWellFormed("(1+2)")); // true
        System.out.println(isWellFormed("((1+2)")); // false
        System.out.println(isWellFormed("(1+{2-3}/4)")); // true
        System.out.println(isWellFormed("(1+{2-3}/4))")); // false
        System.out.println(isWellFormed("(1+{2-3)/4}")); // false
    }
}
