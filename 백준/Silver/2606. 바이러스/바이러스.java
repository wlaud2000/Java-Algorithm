import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

    static int answer = 0;
    static List<List<Integer>> graph = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // 인접 리스트 만들어주기
        int c = Integer.parseInt(br.readLine());

        for(int i=0; i<=c; i++) {
            graph.add(new ArrayList<>());
        }

        int t = Integer.parseInt(br.readLine());

        for(int i=0; i<t; i++) {
            st = new StringTokenizer(br.readLine());
            int key = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());

            graph.get(key).add(value);
            graph.get(value).add(key);
        }

        // dfs로 할지 bfs 할지 재밌는 고민중 ............ 음..... dfs로 결정!!
        boolean[] visited = new boolean[c+1];
        visited[1] = true;
        dfs(1, visited);

        System.out.println(answer);
    }

    public static void dfs(int computer, boolean[] visited) {
        // computer이랑 연결된거를 nextComputer로
        List<Integer> list = graph.get(computer);
        int size = list.size();
        for(int i=0; i<size; i++) {
            int nextComputer = list.get(i);
            // nextComputer visited false면 true로 바꿔주고 answer++해주고 dfs ㄱㄱ
            if(!visited[nextComputer]) {
                visited[nextComputer] = true;
                answer++;
                dfs(nextComputer, visited);
            }
        }
    }
}
