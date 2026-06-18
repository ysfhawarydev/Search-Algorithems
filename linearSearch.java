public class linearSearch {
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5};
    int target = 3;
    int result = linear_Search(arr, target);
    if (result != -1) {
      System.out.println("Element found at index: " + result);
    } else {
      System.out.println("Element not found in the array.");
    }
  }

  public static int linear_Search(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == target) {
        return i;
      }
    }
    return -1;
  }
}
