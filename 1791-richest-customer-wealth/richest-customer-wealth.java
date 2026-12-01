class Solution {
    public int maximumWealth(int[][] accounts) {

        int highestWealth = 0;

        for (int[] customer : accounts) {

            int tempSum = 0;

            for (int balance : customer) {
                tempSum += balance;
            }

            highestWealth = Math.max(highestWealth, tempSum);
        }

        return highestWealth;
    }
}