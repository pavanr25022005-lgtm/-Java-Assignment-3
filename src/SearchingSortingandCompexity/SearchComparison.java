package SearchingSortingandCompexity;

public class SearchComparison {

    // Linear Search
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // Binary Search
    public static int binarySearch(int[] arr, int key) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70}; // must be sorted for binary search
        int key = 40;

        int linearResult = linearSearch(arr, key);
        int binaryResult = binarySearch(arr, key);

        if (linearResult != -1)
            System.out.println("Linear Search: Element found at index " + linearResult);
        else
            System.out.println("Linear Search: Element not found");

        if (binaryResult != -1)
            System.out.println("Binary Search: Element found at index " + binaryResult);
        else
            System.out.println("Binary Search: Element not found");
    }
}