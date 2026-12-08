// 100 * 100 boolean 만들어서 true인것만 몇개인지 세기
// n만큼 반복해서 10만큼 true 하고 answer++해주기
    // 이미 true면 넘어감

import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        int answer = 0;
        
        int n = Integer.parseInt(br.readLine());
        
        boolean[][] board = new boolean[100][100];
        
        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            
            for(int r=a; r<a+10; r++) {
                for(int c=b; c<b+10; c++) {
                    if(board[r][c] == false) {
                        answer++;
                        board[r][c] = true;
                    }
                }
            }
        }
        
        System.out.println(answer);
        
    }
}