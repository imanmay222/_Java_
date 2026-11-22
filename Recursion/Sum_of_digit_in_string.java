class Solution {
    //using the recursive approach to solve the problem.
    public String algorithm(String str,int k){
        if(str.length()<=k){
            return str;
        }

        int s=0;
        String newStr=new String();
        for(int i=0;i<str.length();i++){
            s=s+(str.charAt(i)-'0');
            if((i+1)%k==0 || i==str.length()-1){
                newStr=newStr+String.valueOf(s);
                s=0;
            }
        }

        return algorithm(newStr,k);
    }
    public String digitSum(String s, int k) {
        return algorithm(s,k);
    }
}