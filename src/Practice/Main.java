package Practice;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Test Case 1: Reachable
        int[][] maps1 = {
            {1,0,1,1,1},
            {1,0,1,0,1},
            {1,0,1,1,1},
            {1,1,1,0,1},
            {0,0,0,0,1}
        };
        int result1 = sol.solution(maps1);
        System.out.println("Test Case 1 Result: " + result1); // Expected: 11

        // Test Case 2: Unreachable
        int[][] maps2 = {
            {1,0,1,1,1},
            {1,0,1,0,1},
            {1,0,1,1,1},
            {1,1,1,0,0},
            {0,0,0,0,1}
        };
        int result2 = sol.solution(maps2);
        System.out.println("Test Case 2 Result: " + result2); // Expected: -1

        // Test Case 3: Another Reachable (smaller map)
        int[][] maps3 = {
            {1,1,1},
            {1,1,1},
            {1,1,1}
        };
        int result3 = sol.solution(maps3);
        System.out.println("Test Case 3 Result: " + result3); // Expected: 5 (1,1)->(1,2)->(1,3)->(2,3)->(3,3) or similar

        // Test Case 4: Only start and end, with wall
        int[][] maps4 = {
                {1,0},
                {1,1}
        };
        int result4 = sol.solution(maps4);
        System.out.println("Test Case 4 Result: " + result4); // Expected: 3

        // Test Case 5: Blocked from start
        int[][] maps5 = {
                {1,0},
                {0,1}
        };
        int result5 = sol.solution(maps5);
        System.out.println("Test Case 5 Result: " + result5); // Expected: -1
    }
}