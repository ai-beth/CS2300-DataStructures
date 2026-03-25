
public class MyStackDemoHw {
    public static void main(String[] args) {
        System.out.println("testing MyStack2()...");
        MyStack2<Integer> st1 = new MyStack2<>();
        System.out.println(st1.peek()); // null
        st1.push(10); st1.push(20); st1.push(30);
        System.out.println(st1.pop()); // 30
        System.out.println(st1.pop()); // 20
        System.out.println(st1.peek()); // 10
        st1.push(40);
        System.out.println(st1.pop()); // 40
        System.out.println(st1.pop()); // 10
        System.out.println(st1.pop()); // null

        System.out.println("testing MyStackLL2()...");
        MyStackLL2<Integer> st2 = new MyStackLL2<>();
        System.out.println(st2.peek()); // null
        st2.push(10); st2.push(20); st2.push(30);
        System.out.println(st2.pop()); // 30
        System.out.println(st2.pop()); // 20
        System.out.println(st2.peek()); // 10
        st2.push(40);
        System.out.println(st2.pop()); // 40
        System.out.println(st2.pop()); // 10
        System.out.println(st2.pop()); // null
    }
}
