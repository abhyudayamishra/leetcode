class Solution {
    public int calPoints(String[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
         int sum =0;
         //string ko compare karne ke liye .equals use karte hai
        for(int i =0;i<arr.length;i++){
           if(arr[i].equals("D")) {
           int num = 2 * list.get(list.size()-1);
           list.add(num);
        }
        else if(arr[i].equals("C")) {
         list.remove(list.size()-1);
        }
        else if(arr[i].equals("+")) {
         list.add(list.get(list.size()-1) + list.get(list.size()-2));
        }
        else {
        list.add(Integer.parseInt(arr[i]));
        }
        }
        for(int i =0;i<list.size();i++){
            sum += list.get(i);
        }
        return sum;
    }
}