class Solution {
    public List<Integer> spiralOrder(int[][] arr) {
        List<Integer> list = new ArrayList<>();
        int fr = 0;
        int lr = arr.length-1;
        int fc = 0;
        int lc = arr[0].length-1;
        while(fr<=lr&&fc<=lc){
        for(int i =fc;i<=lc;i++){
            list.add(arr[fr][i]);
        }
        fr++;
        if(fr>lr || fc>lc){
            break;
        }
        for(int j =fr;j<=lr;j++){
            list.add(arr[j][lc]);
        }
        lc--;
        if(fr>lr || fc>lc){
            break;
        }
        for(int m = lc;m>=fc;m--){
            list.add(arr[lr][m]);
        }
        lr--;
        if(fr>lr || fc>lc){
            break;
        }
        for(int n =lr;n>=fr;n--){
            list.add(arr[n][fc]);
        }
        fc++;
        }
        return list;
    }
}