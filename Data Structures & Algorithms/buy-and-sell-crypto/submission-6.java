class Solution {
    public int maxProfit(int[] prices) {
        int l = prices.length;
        if (l <= 1) return 0;
        int minBuy = prices[0];
        int max = 0;

        for (int p: prices) {
            max = Math.max(max, p - minBuy);
            minBuy = Math.min(minBuy, p);
        }
        return max;
    }
}
