class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        // 1st Create a map of number of occurences to number(s), all initialized empty
        val buckets = (0..nums.size).associateWith { mutableListOf<Int>() } 

        // 2nd Convert to iterable and add to the map each number to its number of occurences
        nums.asIterable()
            .groupingBy { it }
            .eachCount()
            .forEach { (num, freq) -> buckets[freq]?.add(num) }

        // 3rd Sort descending and take the top k occurences
        return buckets.values
            .reversed()
            .flatten()
            .take(k)
            .toIntArray()
    }
}
