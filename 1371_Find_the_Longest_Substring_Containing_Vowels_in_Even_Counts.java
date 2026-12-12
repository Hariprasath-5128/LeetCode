import java.util.HashMap;

class Solution {
    public int findTheLongestSubstring(String s) {

        // Bitmasking for (a, e, i, o, u)
        // Prefix XOR + HashMap to store the earliest index of each mask.

        int n = s.length();
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        // Empty prefix: all vowel frequencies are even.
        freqMap.put(0, -1);

        int maxLen = 0;
        int mask = 0;

        for (int i = 0; i < n; i++) {
            char t = s.charAt(i);

            if (t == 'a')
                mask ^= (1 << 0);
            else if (t == 'e')
                mask ^= (1 << 1);
            else if (t == 'i')
                mask ^= (1 << 2);
            else if (t == 'o')
                mask ^= (1 << 3);
            else if (t == 'u')
                mask ^= (1 << 4);

            // Equal prefix masks mean all five vowels occur an even number of times.
            if (freqMap.containsKey(mask))
                maxLen = Math.max(i - freqMap.get(mask), maxLen);
            else
                freqMap.put(mask, i);
        }

        return maxLen;
    }
}