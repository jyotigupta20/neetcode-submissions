class Solution {
    public int lengthOfLongestSubstring(String s) {
        int start = 0;
        int longest = 0;
        Map<Character, Integer> indexMap = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            if(indexMap.containsKey(s.charAt(i))) {
              start = Math.max(start, indexMap.get(s.charAt(i)) + 1);  
            }
            indexMap.put(s.charAt(i), i);
            longest = Math.max(longest, i-start+1);
        }
        return longest;
    }
}
