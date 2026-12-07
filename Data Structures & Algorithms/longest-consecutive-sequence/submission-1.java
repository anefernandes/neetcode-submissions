class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        Set<Integer> consecutive = new HashSet<>();

        //add all values in set
        for(int num : nums){
            consecutive.add(num);
        }

        //find the consecutive walk through nums
        for(int num : nums){
            //get prev num to check if current num are the beginner of the consecutive
            int prev = num - 1;
            
            if(consecutive.contains(prev)){
                continue;
            }
            //conside the current number as beginning
            else {
                int currentConsecutive = 1;
                int next = num + 1;
                while(consecutive.contains(next++)) currentConsecutive++;
                //get the maximum and compare with the current
                longest = Math.max(longest, currentConsecutive);
            }
        }

        return longest;
    }
}