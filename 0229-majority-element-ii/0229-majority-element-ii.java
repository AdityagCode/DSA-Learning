import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int cand1 = 0, cand2 = 0;
        int count1 = 0, count2 = 0;

        // Candidate identification
        for(int i : nums) {

            if(count1 > 0 && cand1 == i) {
                count1++;
            }
            else if(count2 > 0 && cand2 == i) {
                count2++;
            }
            else if(count1 == 0) {
                cand1 = i;
                count1 = 1;
            }
            else if(count2 == 0) {
                cand2 = i;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Verification
        count1 = count2 = 0;

        for(int i : nums) {
            if(i == cand1) count1++;
            else if(i == cand2) count2++;
        }

        List<Integer> list = new ArrayList<>();

        int threshold = nums.length / 3;

        if(count1 > threshold) list.add(cand1);
        if(count2 > threshold) list.add(cand2);

        return list;
    }
}