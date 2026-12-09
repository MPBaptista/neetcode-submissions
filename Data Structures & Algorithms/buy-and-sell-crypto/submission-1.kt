class Solution {
    fun maxProfit(prices: IntArray): Int {
        var left = 0 // Buying day
        var right = 1 // Selling day
        var maxProfit = 0
        var profit: Int
        while (right < prices.size) {
            if (prices[left] < prices[right]) {
                profit = prices[right] - prices[left]
                maxProfit = arrayOf(profit, maxProfit).max()
            }
            else {
                left = right
            }
            right += 1

        }
        return maxProfit
    }
}
