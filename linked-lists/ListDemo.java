

public class ListDemo {

    //Suppose N is the number of elements in the list


    static void displayLinkedList(SLLNode<Integer> node){ //T(N) = O(N)
        //Display all the values of a linked list
        while(node !=null){
            System.out.print(node.info + " ");
            node = node.next;
        }
        System.out.println();
    }


    static SLLNode<Integer> generateLinkedList(int a, int b, int c) {//O(1)
        SLLNode<Integer> node1 = new SLLNode<>(a);
        SLLNode<Integer> node2 = new SLLNode<>(b);
        SLLNode<Integer> node3 = new SLLNode<>(c);

        //return node a->b->b->c
        node1.next = node2;
        node2.next = node3;
        return node1;
    }

    static void add(SLLNode<Integer> node, int val){ //O(N)
        //add a value to the linked list end
        while(node.next !=null)
            node = node.next;
        SLLNode<Integer> newNode = new SLLNode<>(val);
        node.next = newNode;
    }

    static SLLNode<Integer> addAtBeginning(SLLNode<Integer> node, int val){ //O(1)
        SLLNode<Integer> newNode = new SLLNode<>(val);
        newNode.next = node;
        return newNode;

    }

    static SLLNode<Integer> generateLinkedList(int cnt){ //O(cnt)
        //generate a new linked list that starts at 1 upto count
        //eg) generateLinkedLIst(3) returns 1->2->3
        //eg) generateLInkedList(5) returns 1->2->3->4->5
        //assume cnt >= 1
//        SLLNode<Integer> node = new SLLNode<>(1);
//        for(int i=2; i<=cnt; i++)
//            add(node,i);
//        return node;
        SLLNode<Integer> node = new SLLNode<>(cnt);
        for(int i = cnt - 1; i >= 0; i--)
            addAtBeginning(node,i);
        return node;
    }

    static void removeSecond(SLLNode<Integer> node){ //O(1)
        node.next = node.next.next;

    }

    static void splitSecondOneInHalf(SLLNode<Integer> node){ //O(1)
        //Split the second node into two nodes with half the value of original node
        //but if the value is odd, then small half rounds down, large half rounds up
        //eg) 15-> 7 8
        int val1 = node.next.info / 2;
        int val2 = node.next.info - val1;
        node.next.info = val1;
        SLLNode<Integer> newNode = new SLLNode<>(val2);
        newNode.next = node.next.next;

        node.next.next = newNode;
    }

    public static void main(String[] args) {
        SLLNode<Integer> node1 = new SLLNode<>(10);
        SLLNode<Integer> node2 = new SLLNode<>(20);
        SLLNode<Integer> node3 = new SLLNode<>(30);

//        //Make connection to build a list 10->20->30
//        node1.next = node2;
//        node2.next = node3;
//        displayLinkedList(node1);
//        displayLinkedList(node2);
//
//        //Make changes to the connection so that
//        //you have a list 30->20->10
//        node3.next = node2;
//        node2.next = node1;
//        node1.next = null;

//        displayLinkedList(node3);
        SLLNode<Integer> ls = generateLinkedList(20,10,30);
        displayLinkedList(ls); // 20 10 30
        add(ls, 40);
        displayLinkedList(ls); // 20 10 30 40
        add(ls, -5);
        displayLinkedList(ls); // 20 10 30 40 -5

        removeSecond(ls);
        displayLinkedList(ls); //20 30 40 -5

        splitSecondOneInHalf(ls);
        displayLinkedList(ls); // 20 15 15 40 -5

        splitSecondOneInHalf(ls);
        displayLinkedList(ls); // 20 7 8 15 40 -5

        ls = addAtBeginning(ls,3);
        displayLinkedList(ls); //3 20 7 8 15 40 -5


        displayLinkedList(generateLinkedList(3)); //1,2,3
        displayLinkedList(generateLinkedList(5)); //1,2,3,4,5
    }
}
