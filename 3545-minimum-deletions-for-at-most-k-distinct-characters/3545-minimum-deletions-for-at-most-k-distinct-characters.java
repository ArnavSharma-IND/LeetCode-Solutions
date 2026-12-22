
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int deletions = 0;
        int distinct = list.size();

        // Remove characters with minimum frequencies
        for (int i = 0; distinct > k; i++) {
            deletions += list.get(i);
            distinct--;
        }

        return deletions;
    }
}
