class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int curr_lead = arr[n-1];
        arr[n-1] = -1;
        for(int i = n-2; i>=0; i--){
            int temp = arr[i];
            arr[i] = curr_lead;

            if(temp >= curr_lead){
                curr_lead = temp;
            }
        } 
        return arr;
    }
}