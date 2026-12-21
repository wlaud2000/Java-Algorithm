import java.util.*;
import java.io.*;

class Main {
    static int N, M;
    static boolean[] visited;   // 1~N 중 지금 수열에서 쓰고 있는 수
    static int[] arr;           // 고른 수를 자리별로 저장 (크기 M)
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        // 1. N, M 읽기
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        
        // 2. visited = new boolean[N+1], arr = new int[M]
        visited = new boolean[N+1];
        arr = new int[M];
        
        // 3. dfs(0) 한 번 호출
        dfs(0);
        // 4. sb 출력
        System.out.println(sb);
    }

    static void dfs(int depth) {
        // 1. depth == M 이면
        if(depth == M) {
            for(int i=0; i<M; i++) {
                sb.append(arr[i]).append(" ");
            }
            sb.append("\n");
            return;
        }

        // 2. i = 1 ~ N 반복
        for(int i=1; i<=N; i++) {
            if(visited[i]) continue;
            
            visited[i] = true;
            arr[depth] = i;
            dfs(depth+1);
            visited[i] = false;
        }
    }
}