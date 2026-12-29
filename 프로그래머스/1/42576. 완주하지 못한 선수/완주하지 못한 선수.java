import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        HashMap<String, Integer> map = new HashMap<>();

        // 1. participant 인원 수 증가
        for(String name : participant) {
            map.put(name, map.getOrDefault(name,0)+1);
        }
        
        // 2. completion 인원 수 감소
        for(String name : completion) {
            map.put(name, map.getOrDefault(name, 0)-1);
        }
        
        // 3. 남은 인원 1인 선수 찾기
        for(String name : map.keySet()) {
            if(map.get(name) == 1) {
                answer = name;
            }
        }
        return answer;
    }
}