public class que2{

        public static int countRoutes(int n, int[] block) {
            int[] dp = new int[n + 1];
            dp[0] = 1;
            for (int i = 1; i <= n; i++) {
                boolean isBlocked = false;
                for (int j = 0; j < block.length; j++) {
                    if (i == block[j]) {
                        isBlocked = true;
                        break;
                    }
                }

                if (isBlocked) {
                    dp[i] = 0;
                } else {
                    if (i >= 1) {
                        dp[i] += dp[i - 1];
                    }
                    if (i >= 2) {
                        dp[i] += dp[i - 2];
                    }
                    if (i >= 3) {
                        dp[i] += dp[i - 3];
                    }
                }
            }

            return dp[n];
        }

        public static void main(String[] args) {

            int n = 6;
            int[] block = {2, 5};

            System.out.println(countRoutes(n, block));
        }
    }
