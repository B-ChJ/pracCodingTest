package Practice;

public class Main {
    public static void main(String[] args) {

        String[] p1 = {"leo", "kiki", "eden"};
        String[] c1 = {"eden", "kiki"};

        String[] p2 = {"marina", "josipa", "nikola", "vinko", "filipa"};
        String[] c2 = {"josipa", "filipa", "marina", "nikola"};

        String[] p3 = {"mislav", "stanko", "mislav", "ana"};
        String[] c3 = {"stanko", "ana", "mislav"};

        Solution test = new Solution();

        System.out.println(test.solution(p1, c1));
        System.out.println(test.solution(p2, c2));
        System.out.println(test.solution(p3, c3));
    }
}
