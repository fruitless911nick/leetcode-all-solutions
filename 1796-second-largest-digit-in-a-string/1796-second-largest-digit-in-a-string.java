class Solution {
    public int secondHighest(String s) {
        char[] arr=s.toCharArray();
        int first=-1;
        int second=-1;
        for(char c:arr){
            if(Character.isDigit(c)){
                int num=c-'0';
                if(num>first){
                    second=first;
                    first=num;
                }
                else if(num>second && num!=first){
                    second=num;
                }
            }
        }
        return second;
    }
}