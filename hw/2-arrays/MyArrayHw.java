import java.util.ArrayList;
import java.util.Arrays;

public class MyArrayHw {
    int[] elements;
    int numElements;
    public MyArrayHw(){
        elements = new int[5];
        numElements = 0;
    }


    void printArray(){
        System.out.printf("printArray(%d,%d): ",numElements,elements.length);
        for(int i=0; i<numElements; i++)
            System.out.print(elements[i] + " ");
        System.out.println();
    }


    void add(int val){
        if(isFull())
            enlarge();
        elements[numElements++] = val;
    }


    void enlarge(){
        // increase the size of the array 'elements' and keep all the elements in there
        int[] newElements = new int[elements.length*2];
        for(int i=0; i<numElements;i++)
            newElements[i] = elements[i];
        elements = newElements;
    }


    void ensureCapacity(int minCapacity){
        // make sure the capacity (elements.length) is enough for minCapacity
        if(elements.length < minCapacity){
            int[] newElements = new int[minCapacity];
            for(int i=0; i<numElements;i++)
                newElements[i] = elements[i];
            elements = newElements;
        }
    }


    int search(int val){
        return linearSearch(val);
    }
    private int linearSearch(int val){
        for(int i=0; i<numElements; i++)
            if(elements[i] == val)
                return i;
        return -1;
    }


    void remove(int val){
        int idx = search(val);
        if(idx >= 0){
            elements[idx] = elements[numElements-1];
            numElements--;
        }
    }


    boolean isFull() {
        return numElements == elements.length;
    }


    Integer get(int idx){
        if(idx <0 || idx >= numElements)
            return null;
        return elements[idx];
    }


    void set(int idx, int val){
        // Set the element located at idx with the given value.
        // eg) Suppose elements = [10, 5, 20, 14, 30], set(1,99) changes it to [10, 99, 20, 14, 30]
        // Do nothing if idx is invalid.
        if(idx >= 0 && idx < elements.length) {
            elements[idx] = val;
        }
    }


    void add(int idx, int val){
        // Add the given element (val) at the given location (idx)
        // Assume that the given index is valid
        // Send the existing element to the end.
        // eg) Suppose elements = [10, 5, 20, 14]. add(1,99) will change it to [10, 99, 20, 14, 5]
        // Make sure there are enough space for the new element.

        //Check for space for the new element and enlarge if not
        if (isFull()) {
            enlarge();
        }

        //Set a temp value to hold the original value we want to move to the end
        int t = elements[idx];

        //set the specified idx to the specified val
        set(idx,val);

        //Change the final index element to the temp value
        set(numElements,t);

        //Increment numElements++
        numElements++;
    }


    void add(int[] valArray){
        // Add all the elements of the given array 'valArray' at the end of the array 'elements'.
        // Make sure there are enough empty space for the new array.
        // Calling enlarge() once may not be enough. ensureCapacity will be more useful.

        //Calculate the new required capacity
        int requiredCapacity = numElements + valArray.length;

        //Ensure the array has enough capacity
        ensureCapacity(requiredCapacity);

        //Add all elements from valArray to the end of elements
        for (int i = 0; i < valArray.length; i++) {

            //Use set() to place the element at the next available index
            set(numElements, valArray[i]);
            numElements++;  //Increase the number of elements
        }

    }


    Integer max(){
        // Return the maximum value among the existing elements.

        // Return null if empty
        if (numElements == 0) {
            return null;
        }

        //Initialize max with the first element
        int maxVal = elements[0];

        //Iterate through the elements to find the maximum
        for (int i = 1; i < numElements; i++) {
            if (elements[i] > maxVal) {
                maxVal = elements[i]; //Update maxVal if a larger value is found
            }
        }
        return maxVal; //Return the maximum value found
    }


    int[] copy(int start, int end){
        // Return a new copy of the array between index 'start' and 'end' inclusive.
        // eg) Suppose elements = [10, 5, 20, 14, 30]. get(1,3) returns a new array [5, 20, 14]
        // Assume that both index start and end are valid.
        // If start > end, then return the elements in reverse order.
        // eg) Suppose elements = [10, 5, 20, 14, 30]. get(3,1) returns a new array [14, 20, 5]


        //Determine the number of elements to copy
        int length = (start <= end) ? (end - start + 1) : (start - end + 1);

        //Create a new array of the determined length
        int[] newArray = new int[length];

        //Copy elements
        if (start <= end) {

            //Copy in normal order
            for (int i = 0; i < length; i++)
                newArray[i] = elements[start + i];
        }
        else

            //Copy in reverse order
            for (int i = 0; i < length; i++)
                newArray[i] = elements[start - i];

        //Return the new array
        return newArray;
    }
}