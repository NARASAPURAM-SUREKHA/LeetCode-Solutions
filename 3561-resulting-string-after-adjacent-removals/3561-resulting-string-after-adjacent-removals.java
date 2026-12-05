class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for (char ch:s.toCharArray()){
            if(!st.isEmpty()){
                char top=st.peek();
                if((Math.abs(ch-top)==1)||(ch=='a' && top=='z') ||(ch == 'z' && top == 'a')) {
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        StringBuilder ans=new StringBuilder();
        for(char ch:st){
            ans.append(ch);
        }
        return ans.toString();
    }
}
