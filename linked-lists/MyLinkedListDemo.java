
public class MyLinkedListDemo {
    public static void main(String[] args) {
        MyLinkedList<Integer> mynums1 = new MyLinkedList<>();
        mynums1.add(10); mynums1.add(20);
        mynums1.printLinkedList(); // PrintLinkedList(2): 20 10
        System.out.println(mynums1.size()); // 2
        System.out.println(mynums1.get(0)); // 20
        System.out.println(mynums1.get(1)); // 10
        System.out.println(mynums1.get(10)); // null
        System.out.println(mynums1.get(-1)); // null
        System.out.println(mynums1.search(10)); //SLLNode(10)
        System.out.println(mynums1.search(20)); //SLLNode(20)
        mynums1.add(30);
        mynums1.printLinkedList(); //PrintLinkedList(3): 30 20 10
        mynums1.remove(20);
        mynums1.printLinkedList(); //PrintLinkedList(2): 30 10
        mynums1.remove(30);
        mynums1.printLinkedList(); //PrintLinkedList(2): 10

    }
}
