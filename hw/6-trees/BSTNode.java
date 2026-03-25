
public class BSTNode<E> {
    public E info;
    public BSTNode<E> left, right;
    public BSTNode(E val){
        info = val;
        left = right = null;
    }

    @Override
    public String toString() {
        return "BSTNode(" + info + ')';
    }
}
