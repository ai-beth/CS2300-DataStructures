
import java.util.ArrayList;

public class MyStack2<E> extends ArrayList<E> implements StackInterface<E> {

    public void push(E val){
        add(val);
    }

    public E pop(){
        if(isEmpty())
            return null; //Check if the list is empty; return null if so
        return removeLast(); //remove and return the last element in the list
    }

    public E peek(){
        if(isEmpty())
            return null; //Check if the list is empty; return null if so
        return getLast(); //return the last element in the list without removing it
    }
}
