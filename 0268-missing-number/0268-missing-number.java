class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length,sum=0;
        int expectedSum=n*(n+1)/2;
        for(int num:nums){
            sum+=num;
        }
        int missingNum=expectedSum-sum;
        System.out.println(expectedSum);
        return missingNum;
    }
}