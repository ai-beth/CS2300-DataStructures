
public class MyLinkedListHw<E> {
    int numElements;
    SLLNode<E> head;
    public MyLinkedListHw(){
        numElements = 0;
        head = null;
    }

    public MyLinkedListHw(E[] elements) { // O(elements.length)
        for(int i=elements.length-1;i>=0;i--)
            add(elements[i]);
    }

    public void printLinkedList(){ // O(N)
        System.out.printf("printLinkedList(%d): ", numElements);
        SLLNode<E> node = head;
        while(node != null) {
            System.out.print(node.info + " ");
            node = node.next; // move 'node' to the next one
        }
        System.out.println();
    }

    public void add(E val){ // O(1)
        SLLNode<E> newNode = new SLLNode<>(val);
        newNode.next = head;
        head = newNode;
        numElements++;
    }

    SLLNode<E> search(E val){ // O(1) ~ O(numElements)
        // return the node that has the same value as val
        // if val is not found, return null;
        SLLNode<E> node = head;
        while(node != null) {
            // compare and return if match
            if(node.info.equals(val))
                return node;
            node = node.next; // move 'node' to the next one
        }
        // val is not found
        return null;
    }

    public void remove(E val){ // O(1) ~ O(numElements)
        SLLNode<E> node = head, prev = null;
        while(node != null) {
            if(node.info.equals(val)) {
                if(prev == null)
                    head = node.next;
                else
                    prev.next = node.next;
                numElements--;
                return;
            }
            prev = node;
            node = node.next;
        }
    }

    public void set(int idx, E val) { // O(idx)
        // set the node's value at the given index with given value
        // e.g. For a list {10,20,30,40}, set(2,100) will change it into {10,20,100,40}
        // Assume that idx is valid, i.e. 0 <= idx < size()
        SLLNode<E> node = head;
        for(int i = 0; i < idx; i++) {
            node=node.next;
        }
        node.info = val;
    }

    public void addAt(int idx, E val) { // O(idx)
        // insert a node of given value at the given index while pushing some nodes to the right
        // eg) For a list {10,20,30,40}, addAt(2,100) will change it into {10,20,100,30,40}
        // Hint: You may want to stop at idx-1 position to make connections.
        // Assume that idx is valid, i.e. 0<= idx <= size()
        if (idx == 0) {
            add(val); //If inserting at the start, just use the existing add method.
            return;
        }
        SLLNode<E> node = head;
        for (int i = 0; i < idx - 1; i++)
            node = node.next;  //move to the node at idx-1

        //Create the new node and insert it
        SLLNode<E> newNode = new SLLNode<>(val);
        newNode.next = node.next;
        node.next = newNode;
        numElements++;
    }

    public E[] toArray() { // O(numElements)
        // return an array that contains all the elements in the list
        E[] array = (E[]) new Object[numElements];  //create an array to hold the elements
        SLLNode<E> node = head;
        int i = 0;
        while (node != null) {
            array[i++] = node.info; //add the node's value to the array
            node = node.next;
        }
        return array; //return the array containing all elements;
    }

    public MyLinkedListHw<E> clone() { // O(numElements)
        // return a copy of 'this' object.
        // The cloned list and 'this' list should not share any node.
        // In other words, any change to the cloned list should should not cause any change to 'this' list. vice versa.
        MyLinkedListHw<E> clone = new MyLinkedListHw<>();
        SLLNode<E> node = head;

        //Add elements to the cloned list in reverse order
        while (node != null) {
            clone.add(node.info);
            node = node.next;
        }

        //Reverse the clone list to complete original order
        MyLinkedListHw<E> correctOrderList = new MyLinkedListHw<>();
        node = clone.head;
        while (node != null) {
            correctOrderList.add(node.info);
            node = node.next;
        }

        return correctOrderList;
    }
    public void removeAll(E val) { // O(numElements)
        // remove all the nodes with given value
        // eg) If the list is {10, 20, 10, 10, 30}, removeAll(10) will change it as {20, 30}
        SLLNode<E> node = head, prev = null;

        while (node != null) {
            if (node.info.equals(val)) {
                if (prev == null) //remove the head
                    head = node.next;
                else //skip the current node
                    prev.next = node.next;

                numElements--;
            }
            else //only update prev if we didn't remove the current node
                prev = node;

            node = node.next;
        }
    }
}
