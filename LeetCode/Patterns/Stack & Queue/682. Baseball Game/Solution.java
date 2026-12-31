class Solution {
    public int calPoints(String[] s) {
        int ans=0;
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<s.length;i++){
            if(s[i].equals("+")){
                int a=stack.pop();
                int b=stack.pop();
                stack.push(b);
                stack.push(a);
                stack.push(a+b);
            }
            else  if(s[i].equals("C")){
                stack.pop();
            }
            else if(s[i].equals("D")){
                int a=stack.peek();
                stack.push(2*a);
            }
            else{
                stack.push(Integer.valueOf(s[i]));
            }
        }
        while(!stack.isEmpty()){
            ans+=stack.pop();
        }
        return ans;
    }
}