class Solution {
    public String replaceDigits(String s) {
        char[] res=s.toCharArray();
        for(int i=1;i<res.length;i+=2){
            int diff=res[i]-'0';
            res[i]=(char)(res[i-1]+diff);
        }
    return new String(res);
    }

}