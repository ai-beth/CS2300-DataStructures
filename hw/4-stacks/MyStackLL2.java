
import java.util.LinkedList;

public class MyStackLL2<E> extends LinkedList<E> implements StackInterface<E>{

    public void push(E val) {
        super.push(val); //Use the LinkedList push()
    }

    public E pop(){
        if(isEmpty())
            return null; //Check if the list is empty; return null if so
        return super.pop(); //Use the LinkedList pop()
    }

    public E peek(){
        if(isEmpty())
            return null; //Check if the list is empty; return null if so
        return super.peek(); //Use the LinkedList peek()
    }
}
