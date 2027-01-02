class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int arr[] = new int[nums.length];
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        for(int i = 0;i<nums.length;i++){
            if(i%2==0){
                even.add(nums[i]);
            }else{
                odd.add(nums[i]);
            }
        }
        Collections.sort(even);
        Collections.sort(odd);
        Collections.reverse(odd);
        int k =0;
        int j =0;
        for(int i =0;i<arr.length;i++){
            if(i%2==0){
                arr[i] = even.get(k);
                k++;
            }else{
                arr[i] = odd.get(j);
                j++;
            }
        }
        return arr;
    }
}