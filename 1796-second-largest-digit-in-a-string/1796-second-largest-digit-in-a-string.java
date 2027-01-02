class Solution {
    public int secondHighest(String s) {
        int lar = -1;
        int sec_lar = -1;
            for(int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if(ch >= '0' && ch <= '9') {
                    int num = ch - '0';
                    if(num > lar) {
                        sec_lar = lar;
                        lar = num;
                    }
                    else if(num > sec_lar && num != lar) {
                    sec_lar = num;
                    }
                }
            }
            return sec_lar;
    }
}