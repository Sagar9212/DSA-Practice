// Insert an element in an array at a given position.

public class InsertAtPosition {
    public static void main(String[] args) {
        int[] array = {1, 2, 4, 5, 6};
        int elementToInsert = 3;
        int position = 2;
        int[] newArray = insertAtPosition(array, elementToInsert, position);
        for (int num : newArray) {
            System.out.print(num + " ");
        }
    }

    public static int[] insertAtPosition(int[] arr, int element, int position) {
        int n = arr.length;
        if (position < 0 || position > n) {
            throw new IllegalArgumentException("Position out of bounds");
        }
        int[] newArr = new int[n + 1];
        System.arraycopy(arr, 0, newArr, 0, position);
        newArr[position] = element;
        System.arraycopy(arr, position, newArr, position + 1, n - position);
        return newArr;
    }
}