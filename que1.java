public class que1 {

        static int countWays(int n, int[] block) {

            int[] dp = new int[n + 1];
            boolean[] b = new boolean[n + 1];
            for (int i = 0; i < block.length; i++) {
                b[block[i]] = true;
            }

            dp[0] = 1;
            for (int i = 1; i <= n; i++) {
                if (b[i]) {
                    dp[i] = 0;
                }
                else if (i == 1) {
                    dp[i] = 1;
                }
                else {
                    dp[i] = (int)((dp[i-1] + (long)dp[i-2]));
                }
            }

            return dp[n];
        }

        public static void main(String[] args) {

            int n = 6;
            int[] block = {2, 4};

            System.out.println(countWays(n, block));
        }
    }


