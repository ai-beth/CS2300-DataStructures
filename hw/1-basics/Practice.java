
import java.util.Arrays;

public class Practice {


    static double average(int a, int b, int c){
        // Given three values a, b, c, return the average value of those values.
        return (double) (a + b + c) / 3;
    }


    static int min(int a, int b, int c){
        // Given three values a, b, c, return the minimum value.
        return Math.min(a,Math.min(b,c)); //use Math.min to return the minimum of b and c, and then use Math.min to
                                          //return the min of a and that smallest of b or c
    }


    static double Celsius2Fahrenheit(int tempC){
        // Given a temperature in Celsius, return the corresponding temperature in Fahrenheit
        return tempC * 1.8 + 32;
    }


    static double Fahrenheit2Celsius(double tempF){
        // Given a temperature in Celsius, return the corresponding temperature in Fahrenheit
        return (tempF - 32) / 1.8;
    }


    static int FeetInch2Cm(int[] height){
        // Given a height as an int array [feet, inch], return the height in centimeter
        // Round the height to the nearest integer value. eg) 182.6 cm --> 183 cm
        int ft2Inch = height[0] * 12;
        int inch = height[1];
        int totalInch = ft2Inch + inch;
        double inch2Cm = totalInch * 2.54;
        return (int) Math.round(inch2Cm);
    }


    static int[] Cm2FeetInch(int height){
        // Given a height in centimeter, return the height as an int array [feet, inch]
        // Round the height to the nearest integer values inches.
        double cm2Inch = height / 2.54;
        int ft = (int) (cm2Inch / 12);
        int inch = (int) Math.round(cm2Inch % 12);

        int[] htArray = new int[2];
        htArray[0] = ft;
        htArray[1] = inch;
        return htArray; // dummy to avoid syntax error. Change this as needed
    }


    static char charAfer(char ch, int n){
        // Return the n-th character after the given character ch in ASCII order.
        // eg) charAfer('a', 1) returns 'b', charAfer('a', 2) returns 'c', charAfer('1',3) returns '4'
        int value = (int) ch; //convert the char to an int
        return (char) (value + n); //add the int n to the value, and cast it to return char type
    }


    static boolean isBetween(int[] interval, int val){
        // Given an int array interval = [x1, x2],
        // Return true if val is between x1 and x2 (inclusively). Return false otherwise
        // Assume x1 <= x2
        int start = interval[0];
        int end = interval[1];
        boolean tf = val >= start && val <= end; //returns true if the val is greater than or equal to the
        return tf;                               //start AND less than or equal to the end variables
    }


    static boolean overlap(int[] interval1, int[] interval2){
        // Return true if the two intervals overlap. Return false otherwise.
        // Return true if they have any value in common.
        // [1, 3] and [3, 6] are overlapping
        // Assume each interval has two values sorted. eg) interval[0] <= interval[1]

        //get the start and end of each interval
        int start1 = interval1[0];
        int end1 = interval1[1];
        int start2 = interval2[0];
        int end2 = interval2[1];

        //check if the intervals overlap
        return start1 <= end2 && start2 <= end1;

    }


    static double areaTriangle(double a, double b, double c){
        // Given three sides of a triangle, return its area.
        // If any one side is equal or greater than the sum of the other two, it is invalid. Return -1.0 in such case
        // eg) areaTriangle(1,2,3) returns -1.0

        //check if the sides form a valid triangle
        if (a >= b + c || b >= a + c || c >= a + b) {return -1.0;}

        //calculate the semi-perimeter
        double s = (a + b + c) / 2.0;

        //formula to calculate the area of a triangle using three side values
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        return area; //return the area
    }



    public static void main(String[] args) {
        System.out.println();
        System.out.println("testing average()");
        System.out.println(average(1, 2, 3)); // 2.0
        System.out.println(average(1, 2, 10)); // 4.333333333333333
        System.out.println(average(-2, -5, 1)); // -2.0
        System.out.println();

        System.out.println("testing min()");
        System.out.println(min(2, 5, 1)); // 1
        System.out.println(min(-2, 5, 1)); // -2
        System.out.println(min(-2, -5, 1)); // -5
        System.out.println();

        System.out.println("testing Celsius2Fahrenheit()");
        System.out.println(Celsius2Fahrenheit(0)); // 32.0
        System.out.println(Celsius2Fahrenheit(100)); // 212.0
        System.out.println(Celsius2Fahrenheit(-10)); // 14.0
        System.out.println();

        System.out.println("testing Fahrenheit2Celsius()");
        System.out.println(Fahrenheit2Celsius(32)); // 0.0
        System.out.println(Fahrenheit2Celsius(-10)); // -23.333333333333332
        System.out.println(Fahrenheit2Celsius(100)); // 37.77777777777778
        System.out.println(Fahrenheit2Celsius(Celsius2Fahrenheit(35))); // 35.0
        System.out.println();

        System.out.println("testing FeetInch2Cm()");
        System.out.println(FeetInch2Cm(new int[]{6,2})); // 188
        System.out.println(FeetInch2Cm(new int[]{5,5})); // 165
        System.out.println(FeetInch2Cm(new int[]{7,4})); // 224
        System.out.println();

        System.out.println("testing Cm2FeetInch()");
        System.out.println(Arrays.toString(Cm2FeetInch(188))); // [6, 2]
        System.out.println(Arrays.toString(Cm2FeetInch(165))); // [5, 5]
        System.out.println(Arrays.toString(Cm2FeetInch(225))); // [7, 5]
        System.out.println(FeetInch2Cm(Cm2FeetInch(170))); // 170
        System.out.println();

        System.out.println("testing charAfer()");
        System.out.println(charAfer('a', 1)); // b
        System.out.println(charAfer('a', 0)); // a
        System.out.println(charAfer('a', 10)); // k
        System.out.println(charAfer('0', 5)); // 5
        System.out.println(charAfer('B', 40)); // j
        System.out.println();

        System.out.println("testing isBetween()");
        System.out.println(isBetween(new int[]{10,20}, 15)); // true
        System.out.println(isBetween(new int[]{10,20}, 10)); // true
        System.out.println(isBetween(new int[]{10,20}, 20)); // true
        System.out.println(isBetween(new int[]{10,20}, 5)); // false
        System.out.println(isBetween(new int[]{10,20}, 21)); // false
        System.out.println();

        System.out.println("testing overlapping()");
        System.out.println(overlap(new int[]{1,3}, new int[]{2,5})); // true
        System.out.println(overlap(new int[]{2,5}, new int[]{1,3})); // true
        System.out.println(overlap(new int[]{1,10}, new int[]{2,5})); // true
        System.out.println(overlap(new int[]{2,5}, new int[]{1,10})); // true
        System.out.println(overlap(new int[]{1,4}, new int[]{5,10})); // false
        System.out.println(overlap(new int[]{5,10}, new int[]{1,4})); // false
        System.out.println(overlap(new int[]{1,3}, new int[]{3,10})); // true
        System.out.println();

        System.out.println("testing areaTriangle()");
        System.out.println(areaTriangle(1,2,3)); // -1.0
        System.out.println(areaTriangle(5,2,3)); // -1.0
        System.out.println(areaTriangle(1,5,3)); // -1.0
        System.out.println(areaTriangle(3,4,5)); // 6.0
        System.out.println(areaTriangle(1,1,1)); // 0.4330127018922193
        System.out.println(areaTriangle(3,4,2)); // 2.9047375096555625
        System.out.println(areaTriangle(2,2,1)); // 0.9682458365518543

    }
}
