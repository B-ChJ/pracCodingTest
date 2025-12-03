package Practice;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        String[] strings1 = {"sun", "bed", "car"};
        String[] strings2 = {"abce", "abcd", "cdx"};
        System.out.println(Arrays.toString(s.solution(strings1, 1)));
        System.out.println(Arrays.toString(s.solution(strings2, 2)));
    }
}
