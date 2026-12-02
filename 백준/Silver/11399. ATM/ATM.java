import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long answer = 0;
        
        int N = Integer.parseInt(br.readLine().trim());
        int[] ary = new int[N+1];
        int[] dp = new int[N+1];
        
        ary[0] = 0;
        dp[0] = 0;
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        for(int i=1; i<=N; i++) {
            ary[i] = Integer.parseInt(st.nextToken());
        }
        
        Arrays.sort(ary);
        
        dp[1] = ary[1];
        
        for(int i=2; i<=N; i++) {
            dp[i] = dp[i-1] + ary[i];
        }
        
        for(int i=1; i<=N; i++) {
            answer += dp[i];
        }
        
        System.out.println(answer);
    }
} 