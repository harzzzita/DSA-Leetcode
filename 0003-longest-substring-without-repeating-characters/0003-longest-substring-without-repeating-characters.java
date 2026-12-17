class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.get(ch) > 1) {
                char rem = s.charAt(left);
                map.put(rem, map.get(rem) - 1);
                if (map.get(rem) == 0)  map.remove(rem);
                left++;
            }
            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}