class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int m=words.length;
        Set<String>st=new HashSet<>();
        st.add(s);
        String ans="";
        for(int i=0;i<m;i++){
            ans+=words[i];
            System.out.println(ans);
            if(ans.equals(s)) return true;
        }
        return false;
    }
}