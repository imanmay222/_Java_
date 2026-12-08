class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        st.push(asteroids[0]);
        for(int i=1;i<asteroids.length;i++){
            int curr=asteroids[i];
            if(st.isEmpty() || st.peek()<0){
                st.push(curr);
                continue;
            }
            int peek=st.peek();
            if(peek>0 && curr<0){
                //collision case
                //find which is small , 2 conditions

                if(Math.abs(peek)<Math.abs(curr)){
                    while(!st.isEmpty() && st.peek()>0 && Math.abs(st.peek())<Math.abs(curr)){
                        st.pop();
                    }

                    //if after popping , curr and peek becomes similar, then need to pop the peek and NOT to push the curr also in stack.
                    if(!st.isEmpty() && st.peek()>0 && Math.abs(st.peek())==Math.abs(curr)){
                        st.pop();
                        continue;
                    }
                    // check whether to push the current element or not .
                    if(st.isEmpty() || st.peek()<0){
                        st.push(curr);
                    }
                }
                else if(Math.abs(peek)==Math.abs(curr)){
                    //case of equality
                    st.pop();
                }
            }else{
                st.push(curr);
            }
        }

        //now pop from the stack.
        int arr[]=new int[st.size()];

        int k=arr.length;
        for(int i=k-1;i>=0;i--){
            arr[i]=st.pop();
        }
        return arr;
    }
}