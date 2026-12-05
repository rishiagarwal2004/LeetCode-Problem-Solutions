class Solution {
    public String resultingString(String s) {
        Stack<Character>stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(!stack.isEmpty() &&
            (Math.abs(stack.peek() - ch) == 1 ||
            Math.abs(stack.peek() - ch) == 25)){
                stack.pop();
            }
            else{
                stack.push(ch);
            }
        }
        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()) {
            ans.append(stack.pop());
        }

        return ans.reverse().toString();
        
    }
}