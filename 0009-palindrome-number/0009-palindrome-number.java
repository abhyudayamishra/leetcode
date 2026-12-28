class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0){
            return false;
        }
        ArrayList<Integer> list = new ArrayList<>();
        while(x>0){
            int num = x%10;
            list.add(num);
            x = x/10;
        }
        int i =0;
        int j =list.size()-1;
        while(i<=j){
            if(list.get(i) == list.get(j)){
                i++;
                j--;
            }else{
                return false;
            }
        }
        return true;
    }
}