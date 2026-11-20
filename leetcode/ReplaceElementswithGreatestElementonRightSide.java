class Solution {
    public int[] replaceElements(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            if (i == arr.length-1) {
                arr[i] = -1;
                break;
            }

            int j = i+1; //next
            int max = -1;

            while (j < arr.length) {
                max = arr[j] >= max ? arr[j] : max;
                j++;
            }
            arr[i] = max;
        }
        return arr;
    }
}