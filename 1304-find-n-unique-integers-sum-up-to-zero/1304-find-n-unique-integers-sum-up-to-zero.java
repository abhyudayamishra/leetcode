class Solution {
    public int[] sumZero(int n) {
        int arr[] = new int[n];
        int num =1;
        for(int i = 0;i<arr.length;i+=2){
            if(i==arr.length-1){
              arr[i] = 0;
            }else{
                arr[i] = num;
                arr[i+1] = -num;
                num++;
            }
        }
        return arr;
    }
}