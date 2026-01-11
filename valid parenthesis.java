// use stack to store opening bracket and check for closing for each 
// if in first attempt only stack comes empty then return false
// and if condition doesnt satisfy to isTrue(st.peek(),ch) then also return false;
// at last stack should be empty then only it will be valid
class Solution {
    public boolean isBalanced(String s) {
        // code here
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){
                st.push(ch);
            }
            else{
                if(st.isEmpty()) return false;
                if(isTrue(st.peek(),ch)){
                    st.pop();
                }
                else{
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
    public boolean isTrue(char top,char ch){
        if(top=='(' && ch==')') return true;
        if(top=='[' && ch==']') return true;
        if(top=='{' && ch=='}') return true;
        return false;
    }
}
