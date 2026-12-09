class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        reverse_word_dictionary = {}
        
        # Group words by their sorted representation
        for word in strs:
            sorted_word = ''.join(sorted(word))  # Sort characters in the word
            reverse_word_dictionary[sorted_word] = reverse_word_dictionary.get(sorted_word, []) + [word]
        
        # Return grouped anagrams
        return list(reverse_word_dictionary.values())