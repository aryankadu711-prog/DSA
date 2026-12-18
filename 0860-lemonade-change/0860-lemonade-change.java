class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;
        int twenty = 0;
        for (int a : bills) {
            if (a == 5) {
                five++;
            } else if (a == 10) {
                if (five >= 1) {
                    ten++;
                    five--;
                } else {
                    return false;
                }
            } else if (a == 20) {
                if (five >= 1 && ten >= 1) {
                    twenty++;
                    five--;
                    ten--;
                } else if (five >= 3) {
                    five = five - 3;
                    twenty++;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}