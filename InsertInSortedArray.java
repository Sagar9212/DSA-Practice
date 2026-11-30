// Insert an element in a sorted array at the appropriate position.

public class InsertInSortedArray {
    public static void main(String[] args) {
        int[] sortedArray = {1, 3, 5, 7, 9};
        int elementToInsert = 6;
        int[] newArray = insertInSortedArray(sortedArray, elementToInsert);
        for (int num : newArray) {
            System.out.print(num + " ");
        }
    }

    public static int[] insertInSortedArray(int[] arr, int element) {
        int n = arr.length;
        int[] newArr = new int[n + 1];
        int i = 0;
        while (i < n && arr[i] < element) {
            newArr[i] = arr[i];
            i++;
        }
        newArr[i] = element;
        while (i < n) {
            newArr[i + 1] = arr[i];
            i++;
        }
        return newArr;
    }
}