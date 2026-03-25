
public class MyArrayForInt {
    private int[] elements;
    private int numElements;
    public MyArrayForInt(){ // O(1)
        numElements = 0;
        elements = new int[5];
    }

    void printArray(){ // O(numElements)
        System.out.printf("printArray(%d,%d): ",numElements, elements.length);
        for(int i=0; i<numElements; i++) {
            System.out.print(elements[i] + " ");
        }
        System.out.println();
    }

    void enlarge(){ // O(elements.length)
        // Double the size of the array 'elements'
        int[] newArr = new int[2 * elements.length];
        for(int i=0; i<numElements; i++)
            newArr[i] = elements[i];
        elements = newArr;
    }

    void add(int val){ // O(1) ~ O(elements.length), average: O(1)
        // if it is full, increase the size of the array 'elements'
                                        // cost                 // times
        if(isFull())                    // O(1)                 // 1
            enlarge();                  // O(elements.length)   // 1
        elements[numElements++] = val;  // O(1)                 // 1
    }

    int search(int val){ // O(1) ~ O(numElements), average: O(numElements)
        return linearSearch(val);
//        return binarySearch(val);
    }

    private int linearSearch(int val){ // O(1) ~ O(numElements), average: O(numElements)
        for(int i=0; i<numElements; i++)
            if(elements[i] == val)
                return i;
        return -1;
    }

    private int binarySearch(int val){ // O(1) ~ O(log(numElements)), average(log(numElements))
        int start = 0, end = numElements-1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(val == elements[mid])
                return mid;
            else if(val < elements[mid])
                end = mid - 1;
            else // val > elements[mid]
                start = mid + 1;
        }
        return -1;
    }

    void remove(int val){ // O(1) ~ O(numElements), average: O(numElements)
        int idx = search(val);
        if(idx < 0)
            return;
        // copy the last element to the position where val is removed. Remove the last element.
//        elements[idx] = elements[numElements-1];
//        numElements--;
        elements[idx] = elements[--numElements];
    }

    int get(int idx){ // O(1)
        return elements[idx];
    }
    boolean isFull() { return numElements == elements.length; } // O(1)
}
