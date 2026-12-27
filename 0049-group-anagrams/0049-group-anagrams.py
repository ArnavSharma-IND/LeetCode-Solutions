class Solution:
    def groupAnagrams(self, strs: list[str]) -> list[list[str]]:

        mappings = {}

        for word in strs:
            sorted_word = tuple(sorted(word))
            if sorted_word in mappings:
                mappings[sorted_word].append(word)
            else:
                mappings[sorted_word] = [word]
        
        return list(mappings.values())
        