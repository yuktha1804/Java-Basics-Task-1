package basic;

public class ArrayOperations {

    public static void main(String[] args) {

        int[] numbers = {101, 202, 303, 404, 505};

        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        System.out.println("Sum of array elements: " + sum);
    }
}