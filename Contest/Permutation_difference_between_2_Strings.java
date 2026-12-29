class Solution {
    //function to traverse.
    public void traverse(String str,Map<Character,List<Integer>> hm){
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(!hm.containsKey(ch)){
                hm.put(ch,new ArrayList<>());
                hm.get(ch).add(i); //adding the index.
            }else{
                hm.get(ch).add(i); //adding the index.
            }
        }
    }
    
    public long findPermutationDifference(String s, String t) {
        //using the concept of hashmap

        Map<Character,List<Integer>> hm1=new HashMap<>(); //for str s
        Map<Character,List<Integer>> hm2=new HashMap<>(); // for str t

        traverse(s,hm1);
        traverse(t,hm2);

        long diff=0;
        //now traverse the hashmap.
        for(char ch:hm1.keySet()){
            List<Integer> li1=hm1.get(ch);
            List<Integer> li2=hm2.get(ch);

            

            for(int i=0;i<li1.size();i++){
                diff+=Math.abs(li1.get(i)-li2.get(i));
            }
        }
        return diff;
    }
}