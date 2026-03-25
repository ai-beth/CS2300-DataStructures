
public class MyQueue<E> implements QueueInterface<E> {
    E[] elements;

    int front, rear, numElements;
    public MyQueue(){
        elements = (E[]) new Object[5];
        front = 0;
        rear = -1;
        numElements = 0;
    }

    void enlarge(){
        E[] newArr = (E[]) new Object[2 * elements.length];
        for(int i=0, j=front; i<numElements; i++, j=(j+1)%elements.length)
            newArr[i] = elements[j];
        elements = newArr;
        front = 0;
        rear = numElements - 1;
    }

    public void enqueue(E val){
        if(isFull())
            enlarge();

        rear = (rear + 1) % elements.length; //circular
        elements[rear] = val;
        numElements++;

    }
    public E dequeue(){
        if(numElements == 0)
            return null;
        E temp = elements[front];
        front = (front + 1) % elements.length;
        numElements--;
        return temp;
    }
    boolean isFull() {return numElements == elements.length;}
}
