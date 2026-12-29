class Solution {

    //approach is : we can't take neighours also due to circular, last and first elements are also neighbours : so take 2 dp array, one will trverse from 1-idx to last elemnt. 
    
    /// another will traverse from 0-th idx to 2nd-last element.

    //take the max of the last element of both the dp arrays. 
    public int rob(int[] nums){

        //if having only 1 element then..
        if(nums.length==1){
            return nums[0];
        }


        //if having only 2 elements. 
        if(nums.length==2){
            return Math.max(nums[0],nums[1]);
        }
        //using the concept of DP.

        int dp1[]=new int[nums.length-1];
        int dp2[]=new int[nums.length];

        dp1[0]=nums[0];
        dp1[1]=Math.max(nums[0],nums[1]);

        
        for(int i=2;i<=nums.length-2;i++){
            dp1[i]=Math.max(dp1[i-1],nums[i]+dp1[i-2]);
        }

        dp2[1]=nums[1];
        dp2[2]=Math.max(nums[1],nums[2]);
        for(int i=3;i<=nums.length-1;i++){
            dp2[i]=Math.max(dp2[i-1],nums[i]+dp2[i-2]);
        }

        return Math.max(dp1[nums.length-2],dp2[nums.length-1]);
    }
}