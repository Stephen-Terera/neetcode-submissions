class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        for (int num : nums){
            numbers.add(num);
        }
        int best = 0;
        for (int number : numbers){
            if (numbers.contains(number -1)) continue;
            int len = 1;
            while (numbers.contains(number + len)) len++;
            best = Math.max(best,len);
        }
        return best;
        
    }
}
