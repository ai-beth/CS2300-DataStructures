
public class MyQueueLL<E> implements QueueInterface<E> {
    SLLNode<E> front=null, rear=null;
    public void enqueue(E val){
        SLLNode<E> newNode = new SLLNode<>(val);

        if(rear == null){
            front = newNode;
        }
        else{
            rear.next = newNode;
        }
        rear = newNode;
    }

    public E dequeue(){
        if(front == null)
            return null;

        E temp = front.info;
        front = front.next;
        return temp;
    }
}
