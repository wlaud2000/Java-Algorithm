import java.util.*;
import java.io.*;

class Main{
    
    static int answer = 0;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        // 인접리스트
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }
        
        for(int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int key = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());
            
            graph.get(key).add(value);
            graph.get(value).add(key);
        }
        
        boolean[] visited = new boolean[N+1];
        
        for(int i=1; i<=N; i++) {
            if(!visited[i]) {
                visited[i] = true;
                dfs(graph, visited, i);
                answer++;
            }
        }
        System.out.println(answer);
    }
    
    public static void dfs(List<List<Integer>> graph, boolean[] visited, int start) {

        int size = graph.get(start).size();      
        for(int i=0; i<size; i++) {
            int nextStart = graph.get(start).get(i);
            if(!visited[nextStart]) {
                visited[nextStart] = true;
                dfs(graph, visited, nextStart);
            }
        }
        
        
    }
}