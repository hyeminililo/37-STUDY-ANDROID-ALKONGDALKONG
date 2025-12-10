import java.util.*;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int ex[][] = {{3,6}, {4, 3}, {3, 2}, {1, 3}, {1, 2}, {2, 4}, {5, 2}};

        solution.solution(6, ex);
    }
}

class Solution {
    public int solution(int n, int[][] edge) {
        int answer = 0;

        boolean[] visited = new boolean[n+1]; // 방문한 노드면 true로 설정할수 있게 boolean으로 설정

        List<Integer>[] neighbors = new ArrayList[n+1];
        for(int i =1; i<=n; i++) {
            neighbors[i] = new ArrayList<>();
        }

        for(int[] e : edge) { // 인접노드로 받은 정보를 통해 무방향 그래프 만들기
            int a = e[0], b = e[1];
            neighbors[a].add(b);
            neighbors[b].add(a);

        }

        int[] distances = new int[n+1];
        Arrays.fill(distances, -1); // 거리를 -1로 초기화 (도착할 수 없는 노드를 구별할 수 있도록 -1로 초기화)

        Queue<int []> queue = new ArrayDeque<>();
        queue.add(new int[] {1, 0}); // 1번 노드부터 계산하니까 1을 넣어줌
        visited[1] = true;

        // BFS 수행
        while (!queue.isEmpty()){
            int[] u = queue.remove();
            int node = u[0], distance = u[1];

            distances[node] = distance; // 현재 노드 최단 거리 저장
            System.out.println("===========");
            System.out.println("  방문: 노드 " + node + " 거리 " + distance);

            for (int ne : neighbors[node]) {
                if (!visited[ne]) { // 만약 인접한 노드 중 방문하지 않았다면 방문 처리 후, 큐에 추가
                    visited[ne] = true;
                    queue.add(new int[]{ne, distance + 1});
                    System.out.println("큐 추가: 노드 " + ne + " 거리 : " + (distance + 1));
                }
            }
        }

        System.out.println(Arrays.toString(distances));

        // 가장 먼 거리 구하기
        int max = 0;
        for (int d : distances) {
            if (d > max) max = d;
        }

        // 가장 먼 거리의 개수 구하기 
        System.out.println(max);
        for (int d : distances) {
            if (d == max) answer++;
        }

        System.out.println(answer);
        return answer;
    }
}