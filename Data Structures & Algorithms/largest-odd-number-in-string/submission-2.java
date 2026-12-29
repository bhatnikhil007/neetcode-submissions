class Solution {
    public String largestOddNumber(String num) {
        char[] str = num.toCharArray();

        for(int i =str.length-1; i>=0; i--){
            int numb = str[i]-'0';
            if(numb%2!=0){
                return num.substring(0, i+1);
            }
            
        }
        return "";
    }
}
