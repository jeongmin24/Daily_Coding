import java.util.*;

class Solution {
    public int solution(int[] nums) {
        int answer = 0;
        Map<Integer, Integer> map = new HashMap<>();
        
        int length = 0;
        
        for(int num : nums) {
            length++;
        }
        
        for(int num : nums) {
            map.put(num, map.getOrDefault(num,0)+1);
        }
        
        // answer <= nums.length()/2 
        for(int key : map.keySet()) {
            if(answer < length / 2) {
                answer++;
            }
        }
        
        
        return answer;
    }
}