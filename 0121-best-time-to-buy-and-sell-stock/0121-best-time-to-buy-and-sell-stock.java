class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int profit = 0;

        for (int p : prices) {
            if (p < min)
                min = p;
            else {
                if (profit < (p - min))
                profit = (p - min);
            }
        }
        return profit;
    }
}