public class MyLinkedList<E> {
    SLLNode<E> head = null;

    void printLinkedList() {
        // Display all the values of a linked list
        System.out.printf("PrintLinkedList(%d): ", size());
        SLLNode<E> node = head;
        while (node != null) {
            System.out.print(node.info + " ");
            node = node.next;
        }
        System.out.println();
    }

    void add(E val) {
        SLLNode<E> newNode = new SLLNode<>(val);
        newNode.next = head;
        head = newNode;
    }

    SLLNode<E> search(E val) {
        // return the node that is equal to val
        // return null if val is not found
        SLLNode<E> node = head;
        while (node != null) {
            if (node.info.equals(val)) {
                return node;
            }
            node = node.next;
        }
        return null;
    }

    E get(int idx) {
        // return the element value located at index 'idx'
        // Assume the index is valid
        int cnt = 0;
        SLLNode<E> node = head;
        while (node != null) {
            if (cnt == idx) {
                return node.info;
            }
            cnt++;
            node = node.next;
        }
        return null;
    }

    void remove(E val){
        //remove the node that is equal to val
        //if val is not found, then no change to the list
        //if there are multiple, remove the left most one

        SLLNode<E> node = head;
        SLLNode<E> prev = null;
        while (node != null) {
            if (node.info.equals(val)) {
                if(prev == null)
                    head = node.next;
                else
                    prev.next = node.next;
            }
            prev = node;
            node = node.next;

        }

    }

    int size() {
        // return the number of elements in the list
        int cnt = 0;
        SLLNode<E> node = head;
        while (node != null) {
            cnt++;
            node = node.next;
        }
        return cnt;
    }
}

