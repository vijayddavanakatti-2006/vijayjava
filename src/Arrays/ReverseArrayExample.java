package Arrays;

public class ReverseArrayExample {
    public static void main(String[] args) {
        int[] arr = {3, 7, 1, 9, 5};

        System.out.print("Original array: ");
        printArray(arr);
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        System.out.print("Reversed array: ");
        printArray(arr);
    }

    static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
