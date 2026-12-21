
public class AverageOfSlidingWindow {
    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 6, -1, 4, 1, 8, 2};
        int k = 5;

        double[] result = new double[arr.length - k + 1];

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        result[0] = (double) sum / k;

        for (int i = k; i < arr.length; i++) {

            sum = sum + arr[i] - arr[i - k];

            result[i - k + 1] = (double) sum / k;
        }

        for (double avg : result) {
            System.out.print(avg + " ");
        }
    }
}
