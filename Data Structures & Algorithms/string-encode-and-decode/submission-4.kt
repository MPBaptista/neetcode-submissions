class Solution {
    fun encode(strs: List<String>): String {
        var outputString = ""
        for (element in strs) {
            outputString = outputString + element.length.toString() + ","
        }
        return if (strs.isEmpty()) "" else outputString + "#" + strs.joinToString("")
    }

    fun decode(str: String): List<String> {
        var outputString = mutableListOf<String>()
        if (str.isNullOrEmpty()) {
            return outputString
        } else {
            val strings = str.split(",#")
            var lengths = strings[0].split(",").map { it.toInt() }
            var concatString = strings[1]
            for (length in lengths) {
                outputString.add(concatString.take(length))
                concatString = concatString.drop(length)
            }
            return outputString
        }  
    }
}
