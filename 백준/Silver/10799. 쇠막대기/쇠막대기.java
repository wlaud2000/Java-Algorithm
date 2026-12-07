import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        int open = 0; // 현재 겹쳐 있는 쇠막대기 수 (열린 괄호 수)
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                open++;
            } else {
                open--; // 레이저든 막대 끝이든 일단 닫는다
                if (s.charAt(i - 1) == '(') {
                    ans += open;   // 레이저: 겹친 막대 수만큼 조각 생김
                } else {
                    ans += 1;      // 막대 끝: 마지막 꼬리 조각 1개
                }
            }
        }

        System.out.println(ans);
    }
}