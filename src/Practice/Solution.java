package Practice;

import java.util.HashSet;
import java.util.List;

class Solution {
	public static void dfs(List<List<Integer>> graph, int current, boolean[] visited) {
		// 1. 현재 노드를 방문 처리
		visited[current] = true;
		System.out.print(current + " ");

		// 2. 현재 노드의 인접 노드들을 확인
		for (int next : graph.get(current)) {
			// 3. 미방문 노드를 재귀적으로 방문
			if (!visited[next]) {
				dfs(graph, next, visited);
			}
		}
	}
}