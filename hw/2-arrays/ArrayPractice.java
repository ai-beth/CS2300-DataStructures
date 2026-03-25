
public class ArrayPractice {
    static void displayArray(int[] nums) {
        // This function is complete. Here to help your test
        for(int i=0; i<nums.length;i++)
            System.out.print(nums[i] + " ");
        System.out.println();
    }

    static int getMiddle(int[] nums){
        // Return the element located at the middle of the array. Assume that the array is not empty.
        // When there are two middle elements, return the one on the left.
        // eg) getMiddle({10,20,30,40,50}) returns 30
        // eg) getMiddle({10,20,30,40}) returns 20
        // eg) getMiddle({10}) returns 10
        //calculate the index of the midpoint
        int mid = (nums.length-1)/2;
        //return the value of nums at index[mid]
        return nums[mid];
    }

    static int[] getFirstLast(int[] nums){
        // Return a new array of size two that has the first and last element of the array.
        // Assume the input array has at least two elements.
        // getFirstLast({10,20,30,40}) returns {10, 40}

        //create a new array to hold first and last [nums[0], nums[nums.length-1]]
        //-1 to account for index starting at 0 but length starting at 1
        int[] firstLast = new int[2];
        firstLast[0] = nums[0];
        firstLast[1] = nums[nums.length-1];

        return firstLast; //return firstLast
    }

    static int countEven(int[] nums){
        // Return the number of even numbers in the array.
        //initialize a variable to count the even elements
        int count = 0;
        //for-loop to iterate through nums
        for(int i=0; i<nums.length;i++)
            //modulo division to see if the remainder of division by 2 is 0, indicating it is even
            if(nums[i] % 2 == 0)
                    //increase count by 1 if even
                    count++;
        //return count
        return count;
    }

    static int[] addFirst(int[] nums, int val) {
        // Return a new array that includes all the elements of nums and a new element val at the beginning.
        // Let nums = {10, 20}, append(nums, 5) returns a new array {5, 10, 20}

        //new array to hold nums and the appended value(+1)
        int[] tArr = new int[nums.length+1];
        //iterate through nums
        for(int i=0; i<nums.length;i++) {
            //index[0] of the new array is the intended appended val
            tArr[0] = val;
            //tArr index needs one to take into account the appended value,
            //everything else is just copied over from nums after that
            tArr[i + 1] = nums[i];
        }
        return tArr; //return tArr
    }

    static int[] removeRange(int[] nums, int start, int end) {
        // Return a new int array that has all the elements from nums except the ones between start and end.
        // Assume that the index start and end are valid and start <= end.
        // How many elements are removed? Need this expression using the given parameters start and end
        // eg)	Let nums = {10, 20, 30, 40, 50},
        //      removeRange(nums,2,2) will return {10, 20, 40, 50}
        //      removeRange(nums,1,3) will return {10, 50}

        // numRemoved = 'end' index minus the 'start index', to return the number of elements removed
        // add 1 to take into account that length starts at 0
        // [7] - [2] + 1 = remove 6 elements [2,3,4,5,6,7]
        int numRemoved = end - start + 1;

        // new array that holds the same value amount as nums, minus the number of elements removed
        int[] tArr = new int[nums.length - numRemoved];

        //for-loop to iterate through nums and add all the values before 'start' to the temporary array
        for(int i=0; i<start;i++)
            tArr[i] = nums[i];

        //for-loop to add all the values after 'end' to the tArr
        //start this loop at the element directly after our 'end' value (+1)
        //the loop continues until you iterate through nums.length
        //take into account the number of elements removed by subtracting them from the index of i in tArr
        for(int i=end+1; i<nums.length;i++)
            tArr[i-numRemoved] = nums[i];



        return tArr; // return tArr
    }

    static void reverseRange(int[] nums, int start, int end) {
        // Make change to the input array so that
        // the order of elements between index start and end inclusively is reversed.
        // eg) Let nums = {10, 20, 30, 40, 50}, reverseRange(nums,1,3) change it as {10, 40, 30, 20, 50}
        // Assume that the index start and end are valid.
        //void-so it does not return a new array, just changes the one we have

        //elements outside of start and end stay the same
        //while-loop to iterate through only the elements inbetween start and end
        while (start<end) {
            int t = nums[start];//temporary variable for the starting value so we can save it
            nums[start] = nums[end]; //swap the start and end
            nums[end] = t; //ending value is now the starting value

            //move the start and ending indices closer together with each iteration by adding one to the starting index
            //and subtracting one from the ending index
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = new int[] {10,20,30,40,50,60};
        int[] nums2 = new int[] {1,2,3,4,5,6,7,8,9};
        int[] nums3 = new int[] {5,30,2,15,6,99,1,2};

        System.out.println("testing getMiddle()");
        System.out.println(getMiddle(new int[]{10,20,30})); // 20
        System.out.println(getMiddle(new int[]{10})); // 10
        System.out.println(getMiddle(nums1)); // 30
        System.out.println(getMiddle(nums2)); //5

        System.out.println("testing getFirstLast()");
        displayArray(getFirstLast(new int[]{10,20,30})); // 10 30
        displayArray(getFirstLast(nums1)); // 10 60
        displayArray(getFirstLast(nums2)); // 1 9

        System.out.println("testing countEven()");
        System.out.println(countEven(new int[]{10,-20,30,0,5})); // 4
        System.out.println(countEven(new int[]{-2,-1,0})); // 2
        System.out.println(countEven(nums2)); // 4

        System.out.println("testing addFirst()");
        displayArray(addFirst(new int[]{10,20,30},-10)); // -10 10 20 30
        displayArray(addFirst(new int[]{5},-10)); // -10 5
        displayArray(addFirst(nums1, -10)); // -10 10 20 30 40 50 60
        displayArray(addFirst(nums2, -10)); // -10 1 2 3 4 5 6 7 8 9

        System.out.println("testing removeRange()");
        displayArray(removeRange(nums1,1,4)); // 10 60
        displayArray(removeRange(nums1,3,5)); // 10 20 30
        displayArray(removeRange(nums1,2,2)); // 10 20 40 50 60
        displayArray(removeRange(nums2,2,2)); // 1 2 4 5 6 7 8 9
        displayArray(removeRange(nums2,0,5)); // 7 8 9

        System.out.println("testing reverseRange()");
        reverseRange(nums1, 0, 1); displayArray(nums1); // 20 10 30 40 50 60
        reverseRange(nums1, 2, 5); displayArray(nums1); // 20 10 60 50 40 30
        reverseRange(nums1, 0, 5); displayArray(nums1); // 30 40 50 60 10 20
        reverseRange(nums2, 0, 5); displayArray(nums2); // 6 5 4 3 2 1 7 8 9
        reverseRange(nums3, 0, 5); displayArray(nums3); // 5,30,2,15,6,99,1,2
                                                                  // 99 6 15 2 30 5 1 2
    }
}
