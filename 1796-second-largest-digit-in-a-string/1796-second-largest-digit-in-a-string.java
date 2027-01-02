class Solution {
    public int secondHighest(String s) {
        int n1 = Integer.MIN_VALUE;
        int n2 = Integer.MIN_VALUE;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                if(ch-'0' > n1){
                    n2 = n1;
                    n1 = ch-'0';
                }
                else if(ch-'0' > n2 && ch-'0' < n1) n2 = ch-'0';
            }
        }
        return Integer.MIN_VALUE == n2 ? -1 : n2;
    }
}