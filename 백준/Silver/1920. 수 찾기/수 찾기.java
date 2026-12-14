import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] numbers = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
        }

        int m = Integer.parseInt(br.readLine());
        int[] targets = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) {
            targets[i] = Integer.parseInt(st.nextToken());
        }

        int[] answer = new Solution().solution(numbers, targets);

        StringBuilder sb = new StringBuilder();
        for (int a : answer) {
            sb.append(a).append('\n');
        }
        System.out.print(sb);
    }
}

class Solution {

    public int[] solution(int[] numbers, int[] targets) {
        int[] answer = new int[targets.length];

        Arrays.sort(numbers);

        for (int i = 0; i < targets.length; i++) {
            answer[i] = binarySearch(numbers, targets[i]) ? 1 : 0;
        }
        return answer;
    }

    private boolean binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return true;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}