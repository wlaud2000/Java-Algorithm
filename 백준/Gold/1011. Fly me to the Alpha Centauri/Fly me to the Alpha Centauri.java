import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        
        int N = Integer.parseInt(br.readLine());
        
        for(int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            
            long d = (long)y-x;
            
            long k = (long)Math.sqrt(d);
            
            if(d==k*k) {
                sb.append(2*k-1).append("\n");
            } else if(d <= k*k+k) {
                sb.append(2*k).append("\n");
            } else {
                sb.append(2*k+1).append("\n");
            }
        }
        
        System.out.println(sb);
    }
}