import java.util.Scanner;
class Main{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextLong();
        }
        long[] leftSum = new long[n];
        long currentSum = 0;
        for (int i = 0; i < n; i++) {
            currentSum += arr[i];
            leftSum[i] = currentSum;
        }
        long[] rightProd = new long[n];
        long currentProd = 1;
        boolean overflow = false;
        for (int i = n - 1; i >= 0; i--) {
            rightProd[i] = currentProd;
            if (i > 0) {
                // To prevent overflow or handle large numbers, be careful. 
                // However, standard long should handle typical test cases. 
                // Let's check potential overflow or use BigInteger if needed, but long is usually expected.
                try {
                    currentProd = Math.multiplyExact(currentProd, arr[i]);
                } catch (ArithmeticException e) {
                    overflow = true;
                }
            }
        }
        boolean found = false;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n - 1; i++) {
            // Left part: indices 0 to i (inclusive) -> sum is leftSum[i]
            // Right part: indices i+1 to n-1 (inclusive) -> product is rightProd[i+1]
            // Wait, let's verify the product definition. 
            // Right side of split at index i: elements from i+1 to n-1.
            // If i is the split index, left is arr[0...i], right is arr[i+1...n-1].
            // Let's re-verify with Sample 2:
            // 5 elements: 1 3 2 2 3
            // Index 2: left = [1, 3, 2], sum = 1+3+2 = 6
            // right = [2, 3], product = 2 * 3 = 6
            // Here index is 2. leftSum[2] = 6. right side is from i+1 = 3 to n-1.
            // rightProd for i=2: product of elements from 3 to 4, which are arr[3]*arr[4] = 2 * 3 = 6.
            // So right product for split at i is the product of elements from i+1 to n-1.
            long leftS = leftSum[i];
            long rightP = 1;
            boolean pOverflow = false;
            for (int j = i + 1; j < n; j++) {
                try {
                    rightP = Math.multiplyExact(rightP, arr[j]);
                } catch (ArithmeticException e) {
                    pOverflow = true;
                    break;
                }
            }
            if (!pOverflow && leftS == rightP) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(i);
                found = true;
            }
        }
        if (found) {
            System.out.println(sb.toString());
        } else {
            System.out.println("-1");
        }
    }
}