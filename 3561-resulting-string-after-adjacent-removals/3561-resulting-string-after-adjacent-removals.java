class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Stack<Character> stack=new Stack<>();
        for(char c:s.toCharArray()){
            if(!stack.isEmpty()){
                char top=stack.peek();
                int diff=Math.abs(c-top);
                if(diff==1 || diff==25){
                    stack.pop();
                    continue;
                }
            }
                stack.push(c);
            }
        StringBuilder ans=new StringBuilder();
        while(!stack.isEmpty()){
            ans.append(stack.pop());
        }
        return ans.reverse().toString();
        }
}
