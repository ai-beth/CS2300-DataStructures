
public class Recap {


    //sumUpTo function
    //write a function sumUpTo(n) that returns 1 + 2 + up to n
    static int sumUpTo(int n) {
        //sum 1,2,3....10
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }



    //write a function pow(a,b) that returns a to the power of b
    //eg pow(2,3) returns 8d
    static int pow(int a,int b) {

        int p = 1;
        for (int i = 1; i <= b; i++) {
            p = p * a;
        }
        return p;
    }




    //MAIN
    public static void main(String[] args) {
        // display 1,2,3....10
       for (int i = 1; i <= 10; i++) {
           System.out.println(i);
       };
        System.out.println("DONE");



        //sum 1,2,3....10
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("sum = " + sum);



        //write a function sumUpTo(n) that returns 1 + 2 + up to n
        System.out.println(sumUpTo(100));



        //write a function pow(a,b) that returns a to the power of b
        //eg pow(2,3) returns 8d
        System.out.println(pow(2,8));
        System.out.println(pow(2,10));
    }
}
