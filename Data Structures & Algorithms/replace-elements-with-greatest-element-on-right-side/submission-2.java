class Solution {
    public int[] replaceElements(int[] arr) {
        if(arr.length==1){
            return new int[]{-1};
        }
        int largest = arr[arr.length-1];
        arr[arr.length-1]=-1;
        for(int i =arr.length-2; i>=0; i--){
            int left = arr[i];
            arr[i]=largest;
            if(left>largest){
                largest=left;
            }
        }
        return arr;
    }
}