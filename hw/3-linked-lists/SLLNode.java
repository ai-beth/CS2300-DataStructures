
public class SLLNode<E> { //Singly Linked List Node
    E info;
    SLLNode<E> next;
    public SLLNode(E val){
        info = val;
        next = null;
    }

    public String toString(){
        return "SLLNode(" + info + ")";

    }


}
