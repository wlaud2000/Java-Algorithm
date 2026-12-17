import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        // board 채워주기
        int[][] board = new int[n][m];
        
        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<m; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        // bfs로 하겠음
        int dx[] = {-1, 1, 0, 0};
        int dy[] = {0, 0, -1, 1};     
        
        int answer = 0;
        int moreBig = 0;
        
        boolean[][] visited = new boolean[n][m];
        
        Deque<int[]> q = new ArrayDeque<>();
        
        for(int x=0; x<n; x++) {
            for(int y=0; y<m; y++) {
                int count = 0;
                if(!visited[x][y] && board[x][y] == 1) {
                    visited[x][y] = true;
                    count++;
                    q.add(new int[] {x,y});
                    
                    while(!q.isEmpty()) {
                        int[] cur = q.poll();
                        int cx = cur[0];
                        int cy = cur[1];
            
                        for(int i=0; i<4; i++) {
                            int nx = cx+dx[i];
                            int ny = cy+dy[i];
                            
                            if(nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                            if(board[nx][ny] == 0) continue;
                            if(visited[nx][ny]) continue;
                            
                            visited[nx][ny] = true;
                            count++;
                            q.add(new int[] {nx, ny});
                        }
                    }
                    answer++;
                    moreBig = Math.max(moreBig, count);
                }
            }
        }
        System.out.println(answer);
        System.out.println(moreBig);
    }
} 