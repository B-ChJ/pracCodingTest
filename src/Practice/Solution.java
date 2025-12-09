package Practice;

import java.util.HashSet;

class Solution {
    public int[] solution(int[] numbers) {

        HashSet<Integer> answer = new HashSet<>();
        int right = numbers.length - 1;
        while (right > 0) {
            int left = 0;
            while (left < right) {
                answer.add(numbers[left] + numbers[right]);
                left++;
            }
            right--;
        }
        return answer.stream().sorted().mapToInt(Integer::intValue).toArray();
    }
}