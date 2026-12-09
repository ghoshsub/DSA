class Solution {
    // public boolean isValid(String s) {
    //     Stack <Character> st=new Stack<>();

    //     for(int i=0; i<s.length(); i++){
    //         char ch=s.charAt(i);
    //         if(ch == '(' || ch == '{' || ch == '['){
    //             st.push(ch);
    //         }
    //         else if(st.isEmpty()){
    //             return false;
    //         }

    //         else if(ch == ')' && st.peek() != '('){
    //             return false;

    //         }

    //         else if( ch =='}' && st.peek() != '{'){
    //             return false;
    //         }

    //         else if( ch==']' && st.peek() !='['){
    //             return false;
    //         }

            
    //         else{
    //             st.pop();
    //         }
            
    //     }


    //     return st.isEmpty();
    // }



    // -------------------------
     public boolean isValid(String str) {
        Stack<Character> st=new Stack<>();

        for(int i=0; i<str.length(); i++){
            
            if(!st.isEmpty() && st.peek() == '(' && str.charAt(i) == ')'){
                st.pop();
                continue;
            }
            if(!st.isEmpty() && st.peek() == '{' && str.charAt(i) == '}'){
                st.pop();
                continue;
            }
            if(!st.isEmpty() && st.peek() == '[' && str.charAt(i) == ']'){
                st.pop();
                continue;
            }

               st.push(str.charAt(i));
        }
        
        if(!st.isEmpty()){
            return false;
        }

        return true;
       
     }
}