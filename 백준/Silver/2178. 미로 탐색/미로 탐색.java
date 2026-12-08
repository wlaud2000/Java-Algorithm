import java.io.*;
import java.util.*;

class Main{
    
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, 1, -1};   
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        // 판 만들기
        int[][] board = new int[N][M];
        int[][] dist = new int[N][M];
        
        for(int i=0; i<N; i++) {
            String s = br.readLine();
            for(int j=0; j<M; j++) {
                board[i][j] = s.charAt(j) - '0';
            }
        }
        
        // BFS
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[] {0,0});
        dist[0][0] = 1;
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            
            for(int i=0; i<4; i++) {
                int nr = cur[0] + dr[i];
                int nc = cur[1] + dc[i];
                
                // 맵 밖이면 continue, 0이면 continue, 이미 간 곳이면 continue
                if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
                if(board[nr][nc] == 0) continue;
                if(dist[nr][nc] != 0) continue;
                
                dist[nr][nc] = dist[cur[0]][cur[1]] + 1;
                q.add(new int[] {nr, nc});
            }
        }
        
        System.out.println(dist[N-1][M-1]);
    }
    
    
}