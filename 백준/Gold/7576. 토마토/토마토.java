import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        int dx[] = {-1, 1, 0, 0};
        int dy[] = {0, 0, 1, -1};
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        
        int board[][] = new int[N][M];
        int dist[][] = new int[N][M];
        
        // board에서 1인 좌표를 큐에 담음
        Deque<int[]> q = new ArrayDeque<>();
        
        for(int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<M; j++) {
                int cur = Integer.parseInt(st.nextToken());
                board[i][j] = cur;
                if(cur == 1) {
                    dist[i][j] = 0;
                    q.add(new int[]{i,j});
                } else if(cur == -1) {
                    dist[i][j] = -1;
                } else {
                    dist[i][j] = -2;
                }
            }
        }
        
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            
            for(int i=0; i<4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                
                if(nx < 0 || nx >= N || ny < 0 || ny >= M) continue;
                if(board[nx][ny] == -1) continue;
                if(dist[nx][ny] != -2) continue;
                
                q.add(new int[]{nx, ny});
                dist[nx][ny] = dist[x][y] + 1;
            }
        }
        
        int answer = 0;
        for(int i=0; i<dist.length; i++) {
            for(int j=0; j<dist[0].length; j++) {
                int cur = dist[i][j];
                if(cur == -2) {
                    System.out.println(-1);
                    return;
                } else {
                    answer = Math.max(answer, cur);
                }
            }
        }
        System.out.println(answer);
    } 
}