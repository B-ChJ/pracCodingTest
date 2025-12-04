package Practice;

import java.util.Arrays;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        int index = 0;

        while (index < commands.length) {
            for (int[] subArray : commands) {
                int[] temp = Arrays.copyOfRange(array, subArray[0] - 1, subArray[1]);
                Arrays.sort(temp);
                answer[index++] = temp[subArray[2] - 1];
            }
        }
        return answer;
    }
}