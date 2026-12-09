class Solution:
    def isPalindrome(self, s: str) -> bool:
        parsed_string = re.sub(r'[^\w]', ' ', s).replace(" ", "").lower()
        reversed_string = parsed_string[::-1]
        return parsed_string == reversed_string