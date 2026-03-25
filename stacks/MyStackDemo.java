
public class MyStackDemo {
    public static void main(String[] args) {
//        MyStack<Integer> st1 = new MyStack<>();
        MyStack1<Integer> st1 = new MyStack1<>();
        st1.push(10); st1.push(20); st1.push(30);
        System.out.println(st1.pop()); // 30
        System.out.println(st1.pop()); // 20
        st1.push(40);
        System.out.println(st1.pop()); // 40
        System.out.println(st1.pop()); // 10
        System.out.println(st1.pop()); // null
    }
}
