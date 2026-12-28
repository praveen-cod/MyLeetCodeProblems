class Solution {
    public boolean checkZeroOnes(String s) {
        if(s.length() == 1 && s.charAt(0) == '1') return true;
        int one = 0;
        int c = 1;
        for(int i = 0;i<s.length()-1;i++){
            char ch = s.charAt(i);
            char ch2 = s.charAt(i+1);
            if(ch == '1' && ch2 == '1') c++;
            else {
                one = Math.max(one,c);
                c = 1;
            }
        }
        one = Math.max(one ,c);
        c = 1;
        int zero = 0;
          for(int i = 0;i<s.length()-1;i++){
            char ch = s.charAt(i);
            char ch2 = s.charAt(i+1);
            if(ch == '0' && ch2 == '0') c++;
            else {
                zero = Math.max(zero,c);
                c = 1;
            }
        }
        zero = Math.max(zero,c);
        return one > zero;
    }
}