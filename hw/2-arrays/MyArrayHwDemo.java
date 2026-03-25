
public class MyArrayHwDemo {
    static void showArray(int[] nums){
        if(nums == null)
            System.out.println("null");
        else{
            System.out.print("[");
            for(int i=0; i<nums.length-1; i++)
                System.out.print(nums[i] + ",");
            if(nums.length>0)
                System.out.print(nums[nums.length-1]);
            System.out.println("]");
        }
    }
    public static void main(String[] args) {
        MyArrayHw nums1;

        nums1 = new MyArrayHw();
        nums1.add(10); nums1.add(3); nums1.add(8); nums1.add(4);
        nums1.printArray(); // printArray(4,5): 10 3 8 4

        System.out.println("testing set(idx, val)...");
        nums1.set(0,20); nums1.printArray(); // printArray(4,5): 20 3 8 4
        nums1.set(-1,20); nums1.printArray(); // printArray(4,5): 20 3 8 4  // no change
        nums1.set(4,20); nums1.printArray(); // printArray(4,5): 20 3 8 4   // index 4 is inval. no change

        System.out.println("testing add(idx,val)...");
        nums1.add(0,11); nums1.printArray(); // printArray(5,5): 11 3 8 4 20
        nums1.add(2,22); nums1.printArray(); // printArray(6,10): 11 3 22 4 20 8

        System.out.println("testing add(valArray)...");
        nums1.add(new int[]{30,31}); nums1.printArray(); // printArray(8,10): 11 3 22 4 20 8 30 31
        nums1.add(new int[]{-1,-2,-3,-4,-5,-6,-7,-8,-9,0,1,2,3});
        nums1.printArray(); // printArray(21,21): 11 3 22 4 20 8 30 31 -1 -2 -3 -4 -5 -6 -7 -8 -9 0 1 2 3

        System.out.println("testing max()");
        System.out.println(nums1.max()); // 31
        nums1.remove(31);
        System.out.println(nums1.max()); // 30
        nums1.printArray(); // printArray(20,21): 11 3 22 4 20 8 30 3 -1 -2 -3 -4 -5 -6 -7 -8 -9 0 1 2

        System.out.println("testing copy(start, end)");
        showArray(nums1.copy(1,3)); // [3, 22, 4]
        showArray(nums1.copy(7,2)); // [3, 30, 8, 20, 4, 22]
    }
}