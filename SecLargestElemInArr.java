// Find the second largest element in an array.

public class SecLargestElemInArr {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int secondLargest = findSecondLargest(array);
        System.out.println("The second largest element is: " + secondLargest);
    }

    public static int findSecondLargest(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        return (second == Integer.MIN_VALUE) ? -1 : second;
    }
}