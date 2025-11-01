import java.util.Arrays;
/**
 * Practice with manipulation and usage of integer arrays
 *
 * @author Justin Quach
 * @version v1.0
 * @since 10/31/25
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    /**
     * Counts the total length of the array
     * @return acc int, represents the total length of array, 0 if empty
     */
    public int count() {
        int acc = 0;
        for (int num : myArray) {
            acc++;
        }
        return acc;
    }
    /**
     * Gets the sum of each value in array
     * @return acc int, represents the sum of every value in the array
     */
    public int sum() {
        int acc = 0;
        for (int num: myArray) {
            acc += num;
        }
        return acc;
    }
    /**
     * Gets the average mean value of the array
     * @return double, represents the average mean value of the array's 
     * integers
     */
    public double average() {
        return (double)sum()/count();
    }
    /**
     * Finds the largest value in the array
     * @return max int, represents the largest value within the array
     */
    public int findMax() {
        int max = myArray[0];
        for (int num : myArray) {
            max = (num > max) ? num : max;
        }
        return max;
    }
    /**
     * Finds the index of the largest value within the array of integers
     * @return index int, represents the index of the largest value in the 
     * array
     */
    public int findIndexOfMax() {
        int max = myArray[0], index = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (max < myArray[i]) {
                max = myArray[i];
                index = i;
            }
        }
        return index;
    }
    /**
     * prints an int array, nicely formatted
     * @param inArray int[], int array to print
     */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++) {
            System.out.print(inArray[i] + ", ");
        }
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
    /**
     * Simple getter for myArray
     * @return myArray int[], array value stored within instance
     */
    public int[] getArray() {
        return myArray;
    }
    /**
     * Finds the index of the last instance of the value provided
     * @param key int, integer to find the last instance of
     * @return int, -1 if integer not found, otherwise the index of the 
     * last instance of key
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i > 0; i--) {
            if (myArray[i] == key) {return i;}
        }
        return -1;
    }
    /**
     * Finds all indexes of provided value
     * @param key int, integer to find the index values of
     * @return int[], returns an empty array if no value is found, otherwise
     * returns an array of every index the key is found at
     */
    public int[] findAll(int key) {
        int count = 0;
        for (int num : myArray) {
            if (num == key) count++;
        }
        int[] newArray = new int[count];
        int j = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                newArray[j++] = i;
            }
        }
        return newArray;
    }
    /**
     * Creates a copy of the array provided
     * @return int[] - Copy of the array provided
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }
    /**
     * Reverses the given array
     * @param inArray Array to be reversed, directly modifies input array
     * @return inArray, returns the given array but reversed. Input array
     * is directly modified (bad coding practice I think but oh well lol)
     */
    public static int[] reverseArray(int[] inArray) {
        int tmp;
        for (int i = inArray.length - 1, j = 0; i > 0 && i > j; i--, j++) {
            tmp = inArray[i];
            inArray[i] = inArray[j];
            inArray[j] = tmp;
        }
        return inArray;
    }
}