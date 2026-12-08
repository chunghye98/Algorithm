import java.util.*;

class Solution {
    public String solution(int[] food) {
        String answer = "";
        
        for(int i=1; i<food.length; i++) {
            int mid = answer.length() / 2;
            int num = food[i] - food[i] % 2;
            answer = answer.substring(0, mid) + String.valueOf(i).repeat(num) + answer.substring(mid);
        }
        int mid = answer.length() / 2;
        answer = answer.substring(0, mid) + 0 + answer.substring(mid);
        
        return answer;
    }
}