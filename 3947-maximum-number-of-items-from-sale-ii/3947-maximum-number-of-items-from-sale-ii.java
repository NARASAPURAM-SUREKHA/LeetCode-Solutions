class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int min_price = Integer.MAX_VALUE;
        for (int[] item : items) {
            min_price = Math.min(min_price, item[1]);
        }
        int[] freq = new int[n + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        int[] free_count = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            int count = 0;
            for (int j = f; j <= n; j += f) {
                count += freq[j];
            }
            free_count[f] = count - 1;
        }
        TreeMap<Integer, Long> map = new TreeMap<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int gifts = free_count[factor];
            if (gifts > 0 && price < 2L * min_price) {
                map.merge(price, (long) gifts, Long::sum);
            }
        }
        long ans = 0;
        long remaining = budget;
        for (Map.Entry<Integer, Long> entry : map.entrySet()) {
            long price = entry.getKey();
            long count = entry.getValue();
            long take = Math.min(count, remaining / price);
            ans += take * 2;
            remaining -= take * price;
        }
        ans += remaining / min_price;
        return (int) ans;
    }
}