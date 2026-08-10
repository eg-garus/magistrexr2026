package fourteenExr;

public class Main {

    private static int findMaxLengthArr(int[] arr) {
        if (arr == null || arr.length == 0) return -1;

        int[] dp = new int[arr.length];
        int record = 1;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < i; j++) {
                if (arr[j] <= arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            if (dp[i] > record) {
                record = dp[i];
            }
        }

        return record;
    }

    public static void main(String[] args) {
        int[] arr = {10, 100, 20};
        System.out.println(findMaxLengthArr(arr));
    }
}