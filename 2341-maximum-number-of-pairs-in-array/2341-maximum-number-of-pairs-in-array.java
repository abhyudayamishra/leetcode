class Solution {
    public int[] numberOfPairs(int[] nums) {
       Arrays.sort(nums);
       int ans[] = new int[2];
       int pairs = 0;
       int leftover = 0;
       for(int i =0;i<nums.length;i++){
        if(i!= 0 && nums[i] == nums[i-1]){
            continue;
        }
        int count =0;
        for(int j = 0;j<nums.length;j++){
            if(nums[i] == nums[j]){
                count++;
            }
        }
        pairs = pairs + (count/2);
        leftover = leftover+count%2;
       } 
       ans[0] = pairs;
       ans[1] = leftover;
       return ans;
    }
}