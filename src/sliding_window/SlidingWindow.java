package sliding_window;

public class SlidingWindow {
    int windowSum = 0, maxSum = 0;

    int arr[] = {1, 2, 3, 4, 5, 6};
    int k = 3;

    public int getMaxSum() {
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;

        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }

}
