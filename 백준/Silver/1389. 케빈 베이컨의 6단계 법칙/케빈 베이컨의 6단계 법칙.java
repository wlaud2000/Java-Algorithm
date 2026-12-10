import java.util.*;
import java.io.*;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        // 인접리스트 만들기
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        HashMap<Integer, Integer> map = new HashMap<>();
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
        
        // bfs 시작
        for(int i=1; i<=N; i++) {
            Deque<Integer> q = new ArrayDeque<>();
        
            // -1로 초기화
            int[] dist = new int[N+1];
            Arrays.fill(dist, -1);
            
            q.add(i);
            dist[i] = 0;
            while(!q.isEmpty()) {
                int cur = q.poll();
                
                int size = graph.get(cur).size();
                
                for(int j=0; j<size; j++) {
                    int next = graph.get(cur).get(j);
                    if(dist[next] == -1) {
                        q.add(next);
                        dist[next] = dist[cur]+1;
                    }
                }
            }
            
            int sum = 0;
            for(int k=1; k<dist.length; k++) {
                sum += dist[k];
            }
            
            map.put(i, sum);
        }
        
        int answer = Integer.MAX_VALUE;
        int answerKey = 0;
        for(int key : map.keySet()) {
            int sum = map.get(key);
            if(sum < answer || (answer == sum && key < answerKey)) {
                answer = sum;
                answerKey = key;
            }
        }
        
        System.out.println(answerKey);
    }
}