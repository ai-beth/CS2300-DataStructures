
public class MyStack<E> implements StackInterface<E> {
    E[] elements;
    int numElements;
    public MyStack(){
        elements = (E[]) new Object[5];
        numElements = 0;
    }
    void enlarge(){
        E[] newArr = (E[]) new Object[2 * elements.length];
        for(int i=0; i<numElements; i++)
            newArr[i] = elements[i];
        elements = newArr;
    }
    public void push(E val){
        if(isFull())
            enlarge();
        elements[numElements++] = val;
    }
    public E pop(){
        if(numElements == 0)
            return null;
        return elements[--numElements];
    }
    public E peek(){
        if(numElements == 0)
            return null;
        return elements[numElements-1];
    }
    boolean isFull() { return numElements == elements.length; }
}
