class Solution {
    public void duplicateZeros(int[] arr) {
        int possiblezero=0;
        int lastindex=arr.length-1;
        for(int i=0;i<=lastindex-possiblezero;i++){
            if(arr[i]==0){
                if(i==lastindex-possiblezero){
                    arr[lastindex]=0;
                    lastindex--;
                    break;
                }
                possiblezero++;
            }
        }
        int newlastindex=lastindex-possiblezero;
        for(int i=newlastindex;i>=0;i--){
            if(arr[i]==0){
                arr[i+possiblezero]=0;
                possiblezero--;
                arr[i+possiblezero]=0;
            }else
            arr[i+possiblezero]=arr[i];
        }
    }
}