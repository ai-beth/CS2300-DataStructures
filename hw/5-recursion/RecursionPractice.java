
public class RecursionPractice {
    /********************************************
     *
     * Use recursion for all the functions required.
     *
     ********************************************/
    public static int sumMultipleOf2or5FromTo(int a, int b)
    {
        // Return the sum of all numbers from a to b that are either multiple of 2 or 5
        // Assume that a <= b.

        //Base Case: Check if a is greater than b, if so, return 0
        if(a > b) return 0;

        //Check if a is a multiple of 2 OR 5
        //IF it is a sum, return a. Else, return 0
        //move to the next number using a recurrsive call
        return (a % 2 == 0 || a % 5 == 0 ? a : 0) + sumMultipleOf2or5FromTo(a + 1, b);
    }

    public static void printUpTo(int n)
    {
        // print from 1 to n. (printing from n down to 1 is subject to deduction)
        // Use of a helper function is allowed but try without a helper function.
        // Assume both n >= 1.

        //Is there a way to do this without the sout in the test code?

        //Base Case: If n == 1, return 1, with a space to ensure proper formatting
        //return statement has to be here for recurrsion to work
        if(n == 1) {
            System.out.print("1" + " ");
            return;
        };

        //print all numbers from 1 to n-1 using recurrsive call
        printUpTo(n - 1);
        System.out.print(n + " ");
    }

    public static void printFactorsHelper(int n, int divisor)
    {
        // Print the divisor if it divices n, i.e. the remainder is 0
        // recursive call with n and divisor+1.
        if(divisor > n) return ;
        if(n % divisor == 0)
            System.out.print(divisor + " ");
        printFactorsHelper(n, divisor + 1);
    }
    public static void printFactors(int n)
    {
        // This is complete. Nothing to do in this function.
        // This prints all the factors of n using a helper function.
        printFactorsHelper(n, 1);
        System.out.println();
    }

    public static SLLNode<Integer> search(SLLNode<Integer> node, int key)
    {
        // Return the node in the list that is equal to the value of 'key'.
        // Return null if no such node is found.

        // Search recursively through the SLL
        // If node.info matches key, return the node, otherwise call with node.next
        if(node == null) return null;
        if(node.info == key) return node;
        return search(node.next, key);
    }

    public static int findMax(SLLNode<Integer> node)
    {
        // returns the maximum value in the linked list
        // Assume that the list is not empty. There is at least one node.
        // Hint: You only need to compare node.info and the maximum value from the rest of the list.
        //       eg) Suppose the list = [10, 2, 8, 5], compare 10 and the maximum of [2, 8, 5].
        //		 eg) Suppose the list = [2, 8, 5], compare 2 and the maximum of [8, 5].

        if(node.next == null) return node.info;
        return Math.max(node.info, findMax(node.next));	// change this as needed
    }

    public static SLLNode<Integer> addAtTheEnd(SLLNode<Integer> node, int val)
    {
        // Add the new value at the end of the list.
        // If the list is empty, then return a new node with the given value
        if(node == null) return new SLLNode<>(val);
        node.next = addAtTheEnd(node.next,val);

        return node; // change this as needed
    }

    public static boolean subsetSum(SLLNode<Integer> node, int target)
    {
        // returns true if any of subset of numbers[] sum to target
        // For example, The list is {2,3,5,7,11}, target=12
        // a subset {5,7} sums to 12.
        // Another subset {2,3,7} sums to 12 too.
        // If no such subset exist, it returns false.
        // Hint: For each value (node.info), there are two choices
        //		 choice #1: include it, so make the remaining target (target-node.info) with the rest.
        //		 choice #2: exclude it. so make the same target with the rest.
        //		 if choice #1 OR #2 makes the target, return true. Otherwise, return false.
        //		 Note that if the target is not zero but you run out of the list (node is null), it is false.

        //Base Case 1: If target becomes 0, a subset sum has been found
        if (target == 0) return true;

        //Base Case 2: If we've reached the end of the list (node is null) and target is not 0,
        //there's no subset that adds up to the target
        if (node == null) return false;

        //Recursive Step: Check if including or excluding the current node can reach the target
        return subsetSum(node.next, target - node.info) || subsetSum(node.next, target);
    }

    public static SLLNode<Integer> splitHalf(SLLNode<Integer> node)
    {
        // Make change to the list by splitting each element in the list in half.
        // If the number is odd, then the first one gets the remaining 1.
        // eg) List 10, 7 --> List 5, 5, 4, 3
        // Hint:
        // - Create a new node for each node in the list setting its value to half of node.info
        // - Change node.info
        // - Connect the new node to the rest of the processed list
        // - Connect the node to the new node
        // - Return node.

        //Base Case
        if(node == null) return null;

        //new nodes
        //IF the number is odd the first one gets the remaining one
        int half1 = (node.info + 1) / 2;
        int half2 = node.info / 2;

        //Change node.info
        node.info = half1;


        //Connect the node to the newNode
        SLLNode<Integer> newNode = new SLLNode<>(half2);
        newNode.next = node.next;
        node.next = newNode;

        //recursive call on the next original node in the list
        splitHalf(newNode.next);

        //return node
        return node;
    }

    // Following functions are here just to help testing
    static SLLNode<Integer> buildLinkedList(int[] nums) { // O(nums.length)
        SLLNode<Integer> head = null;
        for(int i=nums.length-1;i>=0;i--) {
            SLLNode<Integer> newNode = new SLLNode<Integer>(nums[i]);
            newNode.next = head;
            head = newNode;
        }
        return head;
    }
    static void printLinkedList(SLLNode<Integer> node) { // O(numElements)
        System.out.print("printLinkedList(): ");
        while( node != null) {
            System.out.print(node.info + " ");
            node = node.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println("testin sumMultipleOf2or5FromTo()...");
        System.out.println(sumMultipleOf2or5FromTo(1,5)); // 11
        System.out.println(sumMultipleOf2or5FromTo(8,13)); // 30
        System.out.println(sumMultipleOf2or5FromTo(3,9)); // 23
        System.out.println(sumMultipleOf2or5FromTo(10,15)); // 51

        System.out.println("testin printUpTo()...");
        printUpTo(1); // 1
        System.out.println();
        printUpTo(5); // 1 2 3 4 5
        System.out.println();
        printUpTo(9); // 1 2 3 4 5 6 7 8 9
        System.out.println();
        printUpTo(15); // 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
        System.out.println();

        System.out.println("testin printFactors()...");
        printFactors(12); // 1 2 3 4 6 12
        printFactors(50); // 1 2 5 10 25 50
        printFactors(4); // 1 2 4
        printFactors(35); // 1 5 7 35

        SLLNode<Integer> ls = buildLinkedList(new int[] {11,-5,30,20,4});

        System.out.println("testin search()...");
        System.out.println(search(ls,20)); // SLLNode(20)
        System.out.println(search(ls,12)); // null

        System.out.println("testin findMax()...");
        System.out.println(findMax(ls)); // 30
        System.out.println(findMax(buildLinkedList(new int[]{-10,-2,-5}))); // -2

        System.out.println("testin addAtTheEnd()...");
        SLLNode<Integer> ls1 = buildLinkedList(new int[] {10,20,30});
        printLinkedList(addAtTheEnd(ls1,15)); // printLinkedList(): 10 20 30 15
        printLinkedList(addAtTheEnd(null,0));  // printLinkedList(): 0

        System.out.println("testin subsetSum()...");
        System.out.println(subsetSum(buildLinkedList(new int[]{5,7,11}), 12)); // true
        System.out.println(subsetSum(buildLinkedList(new int[]{5,7,11}), 9)); // false
        System.out.println(subsetSum(buildLinkedList(new int[]{5,-7,11}), 9)); // true
        System.out.println(subsetSum(buildLinkedList(new int[]{5,-7,11}), 10)); // false

        System.out.println("testin splitHalf()...");
        printLinkedList(splitHalf(buildLinkedList(new int[]{10,7}))); // 5 5 4 3
        printLinkedList(splitHalf(buildLinkedList(new int[]{10, 3, 8}))); // 5 5 2 1 4 4
    }
}