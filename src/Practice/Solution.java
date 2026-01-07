package Practice;

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int solution(int[][] maps) {
        int n = maps.length;
        int m = maps[0].length;

        // 방문 여부를 저장할 2차원 배열
        boolean[][] visited = new boolean[n][m];

        // BFS를 위한 큐 (행, 열, 거리)
        Queue<int[]> queue = new LinkedList<>();

        // 상하좌우 이동을 위한 방향 배열
        int[] dr = {-1, 1, 0, 0}; // 상, 하, 좌, 우
        int[] dc = {0, 0, -1, 1}; // 상, 하, 좌, 우

        // 시작 지점 (0, 0)을 큐에 추가, 거리는 1부터 시작 (시작 칸 포함)
        queue.offer(new int[]{0, 0, 1});
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int r = current[0];
            int c = current[1];
            int dist = current[2];

            // 목표 지점에 도달했으면 현재 거리 반환
            if (r == n - 1 && c == m - 1) {
                return dist;
            }

            // 네 방향으로 이동
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                // 맵 경계 안에 있고, 벽이 없으며, 아직 방문하지 않은 곳이면
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && maps[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true; // 방문 처리
                    queue.offer(new int[]{nr, nc, dist + 1}); // 큐에 추가, 거리 1 증가
                }
            }
        }

        // 큐가 비었는데도 목표 지점에 도달하지 못했으면 -1 반환
        return -1;
    }
}