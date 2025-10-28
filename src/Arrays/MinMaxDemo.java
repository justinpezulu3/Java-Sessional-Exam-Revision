package Arrays;

public class MinMaxDemo {
    public static void main(String[] args) {
        int[] arr = new int[10];

        // Fill array with random numbers 1–100
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)(Math.random() * 100) + 1;
        }

        // Print array
        System.out.println("Array: " + java.util.Arrays.toString(arr));

        // Find min & max
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }

        System.out.println("Smallest = " + min);
        System.out.println("Largest  = " + max);
    }
}

