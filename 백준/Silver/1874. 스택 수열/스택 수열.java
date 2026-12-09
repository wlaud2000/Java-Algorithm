import java.util.*;
import java.io.*;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int N = Integer.parseInt(br.readLine());
        
        Deque<Integer> stack = new ArrayDeque<>();
        
        int cur = 1;
        
        for(int i=0; i<N; i++) {
            int num = Integer.parseInt(br.readLine());
            
            while(cur <= num) {
                stack.push(cur);
                cur++;
                sb.append("+").append("\n");
            }
            
            if(stack.peek() == num) {
                stack.pop();
                sb.append("-").append("\n");
            } else {
                System.out.println("NO");
                return;
            }
        }
        
        System.out.println(sb);
        return;
    }
}