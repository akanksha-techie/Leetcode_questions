class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        int i = 1;
        while(i < arr.length) {
            int x = arr[i] - '0';
            arr[i] = (char)(arr[i - 1] + x);
            i += 2;
        }
        return new String(arr);
    }
}