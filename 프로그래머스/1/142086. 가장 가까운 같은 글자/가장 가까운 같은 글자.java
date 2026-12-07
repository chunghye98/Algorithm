import java.util.*;

class Solution {
    public int[] solution(String s) {
        int[] answer = new int[s.length()];
        int[] strArr = new int[26];
        Arrays.fill(strArr, -1);
        for(int i=0; i<s.length(); i++) {
            if(strArr[s.charAt(i)-'a'] == -1) {
                answer[i] = -1;
            } else {
                answer[i] = i - strArr[s.charAt(i) - 'a'];
            }
            strArr[s.charAt(i)-'a'] = i;
        }
        
        return answer;
    }
}