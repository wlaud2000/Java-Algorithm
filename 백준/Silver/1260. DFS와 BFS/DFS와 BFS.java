import java.util.*;
import java.io.*;

class Main{
    
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        // 기본 정보 파싱
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int V = Integer.parseInt(st.nextToken());
        
        // 인접리스트 만들기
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
        
        for(int i=1; i<=N; i++) {
            Collections.sort(graph.get(i));
        }
        
        // dfs 시작
        boolean[] visited = new boolean[N+1];
        visited[V] = true;
        sb.append(V).append(" ");
        dfs(graph, visited, V);
        
        sb.append("\n");
        
        // bfs 시작
        Deque<Integer> q = new ArrayDeque<>();
        int[] dist = new int[N+1];
        Arrays.fill(dist, -1);
        
        q.add(V);
        dist[V] = 0;
        
        while(!q.isEmpty()) {
            int cur = q.poll();
            
            sb.append(cur).append(" ");
            
            int size = graph.get(cur).size();
            for(int i=0; i<size; i++) {
                int nv = graph.get(cur).get(i);
                if(dist[nv] == -1) {
                    dist[nv] = dist[cur] + 1;
                    q.add(nv);
                }
            }
        }
        
        System.out.println(sb);
    }
    
    public static void dfs(List<List<Integer>> graph, boolean[] visited, int V) {
        int size = graph.get(V).size();
        
        for(int i=0; i<size; i++) {
            int nv = graph.get(V).get(i);
            if(!visited[nv]) {
                visited[nv] = true;
                sb.append(nv).append(" ");
                dfs(graph, visited, nv);
            }
        }
    }
}