
public class MyArray<E> {
    private E[] elements;
    private int numElements;
    public MyArray(){
        numElements = 0;
        elements = (E[]) new Object[5];
    }
    void printArray(){
        System.out.printf("printArray(%d, %d): ", numElements, elements.length);
        for(int i=0; i<numElements; i++)
            System.out.print(elements[i] + " ");
        System.out.println();
    }
    E get(int idx){
        return elements[idx];
    }
    int size(){
        return numElements;
    }
    private void enlarge(){
        E[] newArr = (E[]) new Object[elements.length*2];
        for(int i=0; i<numElements; i++)
            newArr[i] = elements[i];
        elements = newArr;
    }
    void add(E val){
        if(isFull())
            enlarge();
        elements[numElements++] = val;
    }
    int search(E val){
        return linearSearch(val);
    }
    private int linearSearch(E val){
        for(int i=0; i<numElements; i++)
            if(elements[i].equals(val))
                return i;
        return -1;
    }
    private int binarySearch(E val){
        int start = 0, end = numElements-1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(val.equals(elements[mid]))
                return mid;
            else if(((Comparable)val).compareTo(elements[mid]) < 0) //if(val < elements[mid])
                end = mid - 1;
            else // val > nums.length
                start = mid + 1;
        }
        return -1;
    }
    void remove(E val){
        int idx = search(val);
        if(idx >= 0){
            elements[idx] = elements[numElements-1];
            numElements--;
        }
    }
    E max(){
        // Return the maximum value in the array
        if(numElements == 0)
            return null;
        E maxV = elements[0];
        for(int i=1; i<numElements; i++)
            if(((Comparable)elements[i]).compareTo(maxV) > 0) //if(elements[i] > maxV)
                maxV = elements[i];
        return maxV;
    }
    void sort(){
        // sort the array elements in ascending (non-descending).
        for(int i=0; i<numElements-1;i++)
        {
            int minIdx = i;
            for(int j=i+1; j<numElements; j++)
                if(((Comparable)elements[j]).compareTo(elements[minIdx]) < 0)//if(elements[j] < elements[minIdx])
                    minIdx = j;
            E temp = elements[i];
            elements[i] = elements[minIdx];
            elements[minIdx] = temp;
        }
    }
    private boolean isFull(){
        return numElements == elements.length;
    }
}
