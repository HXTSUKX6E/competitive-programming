class Solution {
    public int maxProfit(int[] prices) {
        // идея - предыдущий день всегда будет выгоднее, потому то покупаем дешевое самое)
        int best = 0;
        int min = prices[0];
        for (int price : prices) {
            int summ = price-min;
            if (price < min) min = price;
            if (summ > best) best = summ;
        }
        return best;
    }
}