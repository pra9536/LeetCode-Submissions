class Solution {
    public int myAtoi(String s) {
        int sign = 1;

        long res = 0;

        int i = 0;

        for(i = 0; i<s.length(); i++) {
            if(s.charAt(i) != ' ') break;
        }

        if(i == s.length()) return (int)res;

        if(s.charAt(i) == '-') {
            i++;
            sign = -1;
        }
        else if(s.charAt(i) == '+') i++;
        
        for(; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch < '0' || ch > '9') break;
            int val = ch - '0';
            res = res * 10 + val;
            if(res * sign > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if(res * sign < Integer.MIN_VALUE) return Integer.MIN_VALUE;
            
        }

        return (int)(res * sign);

    }
}