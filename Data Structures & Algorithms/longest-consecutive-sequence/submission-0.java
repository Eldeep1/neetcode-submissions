
class Solution {
    public int longestConsecutive(int[] nums) {
        int max =0;
        Set<Integer> numSet = new HashSet<>();

        for(int num : nums){
            numSet.add(num);
        }
        for(int num: numSet){

            if(!numSet.contains(num-1)){
                int currentNum = num;
                int currentStreak=0;
                while(numSet.contains(currentNum)){
                    currentNum++;
                    currentStreak++;
                }           
                max = Math.max(max, currentStreak);

            }
        }
        return max;
    }
}
