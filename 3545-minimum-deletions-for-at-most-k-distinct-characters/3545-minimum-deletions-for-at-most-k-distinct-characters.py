
class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        freq = {}

        # Count character frequencies
        for ch in s:
            freq[ch] = freq.get(ch, 0) + 1

        # Sort frequencies in ascending order
        frequencies = sorted(freq.values())

        deletions = 0
        distinct = len(frequencies)

        # Remove characters with minimum frequencies
        for f in frequencies:
            if distinct <= k:
                break

            deletions += f
            distinct -= 1

        return deletions
