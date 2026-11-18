class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int summ = 0;
        int dev = capacity;
        for (int i = 0; i < plants.length; i++) {
            if (plants[i] > dev) {
                dev = capacity;
                summ+=2*i;
            }
            summ+=1;
            dev-=plants[i];
        }
        return summ;
    }
}