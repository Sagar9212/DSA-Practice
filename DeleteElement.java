// Delete an element from an array.

public class DeleteElement {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int elementToDelete = 3;
        int[] newArray = deleteElement(array, elementToDelete);
        for (int num : newArray) {
            System.out.print(num + " ");
        }
    }

    public static int[] deleteElement(int[] arr, int element) {
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == element) {
                count++;
            }
        }
        if (count == 0) {
            return arr;
        }
        int[] newArr = new int[n - count];
        int index = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != element) {
                newArr[index++] = arr[i];
            }
        }
        return newArr;
    }
}