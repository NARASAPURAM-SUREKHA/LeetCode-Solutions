class Solution {
    public int secondHighest(String s) {
        int larg = -1;
        int sl= -1;
        for (int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int dig= ch-'0';
                if(dig >larg) {
                    sl= larg;
                    larg= dig;
                } else if(dig< larg&& dig >sl){
                    sl =dig;
                }
            }
        }
        return sl;
    }
}