class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;

        // поиск макс
        for (int i = 0; i < piles.length; i++) {
            if (piles[i] > max) max = piles[i];
        }

        int l = 1;
        int r = max;

        // границы - k съеденныъ в час
        while (l < r) {
            long hours = 0;
            int k = (l + r - 1) / 2;

            // считаем часы за скок сожрет
            for (int i = 0; i < piles.length; i++) {
                hours+=(piles[i] + k - 1) / k; // важно, чтоб не добавлять лишний час (вместо piles[i] / k)
            }

            if (hours <= h) r = k; // bin search
            else l = k + 1;
        }
        return l;
    }
}