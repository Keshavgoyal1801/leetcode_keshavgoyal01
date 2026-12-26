class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> result = new ArrayList<>();
        for (int i = 0; i < candies.length; i++) {
            int total = candies[i] + extraCandies;
            boolean canBeGreatest = true;
            for (int j = 0; j < candies.length; j++) {
                if (total < candies[j]) {
                    canBeGreatest = false;
                    break;
                }
            }
            result.add(canBeGreatest);
        }
        return result;
    }
}