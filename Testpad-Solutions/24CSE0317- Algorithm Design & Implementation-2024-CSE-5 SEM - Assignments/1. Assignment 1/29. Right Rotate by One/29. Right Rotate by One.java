import java.util.*;
class Solution {
    public void rightRotate(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;
    }
}