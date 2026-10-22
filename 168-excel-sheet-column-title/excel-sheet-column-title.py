class Solution:
    def convertToTitle(self, columnNumber: int) -> str:
        res = []

        while(columnNumber>0):
            columnNumber -= 1

            reminder = columnNumber%26

            res.append(chr(ord('A') + reminder))

            columnNumber //= 26

        return ''.join(res[::-1])

