package Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		// 1. 그래프 초기화
		List<List<Integer>> graph = new ArrayList<>();

		// 2. 노드 수 설정
		int N = 6; // 노드 수 (0 ~ 5)
		for (int i = 0; i < N; i++) {
			graph.add(new ArrayList<>()); // 각 노드의 인접 리스트 초기화
		}

		// 3. 간선 정보 정의
		int[][] edges = {
			{0, 1}, {0, 2}, {0, 5},  // 0과 연결된 간선들
			{1, 2},                   // 1과 연결된 간선들
			{2, 3}, {2, 4},          // 2와 연결된 간선들
			{3, 1}                    // 3과 연결된 간선들
		};

		// 4. 무향 그래프 생성 (양방향 간선 추가)
		for (int[] edge : edges) {
			// 각 간선의 양쪽 노드에 서로를 추가
			graph.get(edge[0]).add(edge[1]);
			graph.get(edge[1]).add(edge[0]);
		}

		// 5. DFS 실행을 위한 방문 배열 초기화
		boolean[] visited = new boolean[N];

		// 6. DFS 실행 (0번 노드부터 시작)
		System.out.print("DFS 방문 순서: ");
		Solution solution = null;
		solution.dfs(graph, 0, visited);
	}
}
