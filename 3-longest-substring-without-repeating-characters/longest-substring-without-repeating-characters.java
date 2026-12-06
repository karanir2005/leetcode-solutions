class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0;
        int maxLen = 0;

        char[] c = s.toCharArray();

        Map<Character, Integer> map = new HashMap<>();

        for (int i=0; i<s.length(); i++){
            if (map.containsKey(c[i])){
                l=Math.max(l, map.get(c[i])+1);
            }

            map.put(c[i], i);

            if((i-l+1)>maxLen){
                maxLen = i-l+1;
            }

        }

        return maxLen;


    }
}

//important thing is that l cannot go lower than current value because window only moves forward.