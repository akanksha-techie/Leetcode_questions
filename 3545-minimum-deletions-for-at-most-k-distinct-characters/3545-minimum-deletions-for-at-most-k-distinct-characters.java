class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        int[] count = new int[26];
        int index = 0;
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                count[index++] = freq[i];
            }
        }
        if(index <= k){
            return 0;
        }
        Arrays.sort(count, 0, index);
        int ans = 0;
        for(int i = 0; i < index - k; i++){
            ans += count[i];
        }
        return ans;
    }
}