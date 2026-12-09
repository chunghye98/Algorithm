import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        int min = Integer.MAX_VALUE;
        for(int time : times) {
            min = Math.min(time, min);
        }
        
        long left = 0;
        long right = (long) n * min;
        long answer = right;
        while(left <= right) {
            long mid = left + (right - left) / 2;
            if(check(mid, times, n)) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return answer;
    }
    
    public boolean check(long mid, int[] times, int n) {
        long num = 0;
        for(int time : times) {
            num += mid / time;
            if(num >= n) return true;
        }
        
        return false;
    }
}