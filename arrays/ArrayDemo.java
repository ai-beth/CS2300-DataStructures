
public class ArrayDemo {


    //displayArray
    static void displayArray(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();

    }


    //swapFirstSecond
    static void swapFirstSecond(int[] nums) {
        //make changes to the input array by exchanging the first and second elements
        //eg) nums1 = [10, 20, 30], this function changes it to [20, 10, 30]
        int t = nums[0];
        nums[0] = nums[1];
        nums[1] = t;
    }



    //swapFirstSecondNew
    static int[] swapFirstSecondNew(int[] nums) {
        //create/return an array that has all elements of nums, but first and second elements swapped
        int[] newArray = new int[nums.length];
        newArray[0] = nums[1];
        newArray[1] = nums[0];
        for (int i = 2; i < nums.length; i++) {
            newArray[i] = nums[i];
        }
        return newArray;
    }


    //shiftLeft
    static void shiftLeft(int[] nums) {
        //make changes to the array nums so that
        //all the elements of nums shift left. The leftmost element will be dropped
        //eg) let nums = {10, 20, 30, 40}, shiftLeft(nums) will change it to {20, 30, 40}
        for (int i = 0; i < nums.length - 1; i++) {
            nums[i] = nums[i + 1];
        }
    }


    //shiftRight
    static void shiftRight(int[] nums) {
        //make changes to array nums so that all the elemnts chift right
        //the rightmost element will be dropped
        //eg.) let nums = {10,20,30,40}, shiftRight(nums) will change it to {10,10,20,30}
        for (int i = nums.length - 1; i > 0; i--) {
            nums[i] = nums[i - 1];
        }
    }


    //add
    static int[] add(int[] nums, int val) {
        //create and return a new array that has all the elements of nums
        //plus the new element at the end
        //Let nums = 10 20 30, add(nums, 5) returns 10, 20, 30, 5
        int[] newArr = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            newArr[i] = nums[i];
            newArr[nums.length] = val;
        }
        return newArr;
    }


   static int[] add(int[] nums1, int[] nums2) {
        //create and return a new array that has all the elements from nums1
        //followed by all the elements from nums2
        //lets nums1= 10 20 30 and nums2 = 40 50, returns 10 20 30 40 50
       int[] newArr = new int[nums1.length + nums2.length];

       //copy from nums1
       for (int i = 0; i < nums1.length; i++) {
           newArr[i] = nums1[i];
       }

       //copy from nums2
       for (int i = 0; i < nums2.length; i++)
           newArr[i+ nums1.length] = nums2[i];

       return newArr;


       //this one is less efficient because it creates too many new arrays
       //will run slow..Time complexity eise, it is terrible
       //int[] newArr = add(nums1,nums2[0]);
       //for(int i = 1; i<nums2.length;i++)
           //newArr = add(newArr, nums2[i]);
       //return newArr;

    }


    static int[] removeLast(int[] nums) {
        //create and return a new array that has all the elements of the array except the last element
        int[] newArr = new int[nums.length - 1];

        for (int i = 0; i < nums.length-1; i++) {
            newArr[i] = nums[i];
        }
        return newArr;
    }

    static int[] removeFirst(int[] nums) {
        //create and return a new array that has all the elements of the array except the first element
        int[] newArr = new int[nums.length - 1];

        for (int i = 0; i < nums.length-1; i++) {
            newArr[i] = nums[i + 1];
        }
        return newArr;
    }

    static int countPositive(int[] nums) {
        //return the number of positive elements in the array
        int count = 0;
        for (int i=0;i<nums.length;i++)
            if (nums[i] > 0)
                count++;
        return count;
    }

//    static int countEven(int[] nums) {
//        //return the number of positvive elements in the array
//        int posCount = 0;
//        for (int i=0;i<nums.length;i++)
//            if (nums[i] % 2 == 0) {
//                posCount++;
//            }
//        return posCount;
//    }

    static int findMax(int[] nums){
        //return the maximum element value from the input array
        //assume the array is not empty
        int maxV = nums[0];
        for (int i=1; i <nums.length; i++)
            if (nums[i] > maxV)
                maxV = nums[i];
        return maxV;
    }


    static void selectionSort(int[] nums){
        //make change to the array so that it is sorted in non-descending

        for (int j=0; j< nums.length-1;j++){
            int minIndex = j;
            for (int i = j+1; i < nums.length; i++) {
                if (nums[i] < nums[minIndex])
                    minIndex = i;

                //swap nums[i] with minV
                int t = nums[j];
                nums[j] = nums[minIndex];
                nums[minIndex] = t;
            }
        }
    }


    static int linearSearch(int[] nums, int val){
        //return the index of the leftmost element that is equal to val
        //return -1 if val is not found
        for(int i = 0; i<nums.length;i++)
            if (nums[i] == val)
                return i;
        return -1;
    }


    static int binarySearch(int[] nums, int val){
        //return the index of an element that is equal to val
        //negative one if value not found
        //assuming the array is sorted in nondescending
        int start = 0,end = nums.length - 1;

        while(start <= end) {
            int mid = (start+end) / 2;
            if(val == nums[mid])
                return mid;
            else if(val < nums[mid])
                end = mid - 1;
            else //val > nums[mid]
                start = mid + 1;
        }
        return -1;


    }


    //main to test
    public static void main(String[] args) {
        int[] nums1;
        nums1 = new int[5];
        nums1[0] = 10;
        nums1[1] = 20;
        nums1[2] = 30;
        displayArray(nums1); // 10 20 30 0 0
        System.out.println(linearSearch(nums1,20)); // 1
        System.out.println(linearSearch(nums1,0)); // 3
        System.out.println(linearSearch(nums1,10));// 0
        System.out.println(linearSearch(nums1,5)); // -1
        System.out.println(linearSearch(new int[]{-1,-2,-3},-3)); //2

        System.out.println(binarySearch(new int[]{10,20,30,40,50},20));
        System.out.println(binarySearch(new int[]{10,20,30,40,50},50));
        System.out.println(binarySearch(new int[]{10,20,30,40,50},10));

//        selectionSort(nums1);
//        displayArray(nums1); // 0 0 10 20 30

//        System.out.println(findMax(nums1)); // 30
//        System.out.println(findMax(new int[] {-1,-2,-3})); // -1

//        displayArray(nums1); // 10 20 30 0 0
//        displayArray(nums1);
//        System.out.println(countPositive(nums1)); //zero doesnt count as positive
//        displayArray(removeFirst(nums1)); // 20 30 0 0
//        displayArray(add(nums1,new int[]{40,50})); //10 20 30 0 0 40 50    this is a new array and does not change nums1
//        displayArray(removeLast(nums1)); //10 20 30 0
//        nums1[nums1.length - 1] = nums1[0];
//        displayArray(nums1); // 10 20 30 0 10
//        swapFirstSecond(nums1);
//        displayArray(nums1); // 20 10 30 0 10
//        int[] nums2 = swapFirstSecondNew(nums1);
//        displayArray(nums2); // 10 20 30 0 10
//        displayArray(nums1); // 20 10 30 0 10
//        //displayArray(add(nums1, 5)); //20 10 30 0 10 5
//        //displayArray(add(new int[]{10}, -20)); //10 -20
//        shiftLeft(nums1);
//        displayArray(nums1); //10 30 0 10 10
//        shiftRight(nums1);
//        displayArray(nums1); //10 10 30 0 10
//        displayArray(add(nums1, 5)); //10 10 30 0 10 5
//        displayArray(add(new int[]{10},-20)); //10, -20

    }
}

