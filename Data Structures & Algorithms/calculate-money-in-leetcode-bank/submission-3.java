class Solution {
    public int totalMoney(int n) {
        int money=n;
        int sevMulti = money/7;
        int singular = money%7;
        int total=0;
        for(int i =0; i<sevMulti; i++){
            if(sevMulti==0){
                break;
            }
            total+= ((2*i)+8) * (7) / 2;
        }
        if(singular!=0){
            total+=(sevMulti+1+sevMulti+singular)*(singular)/2;
        }
        
        return total;
    }
}
