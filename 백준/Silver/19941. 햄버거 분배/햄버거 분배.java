import java.util.*;
import java.io.*;

public class Main {


    static boolean[] isSelected;
    static int max;
    static char[] benches;
    static int N;

    public static void select(Deque<Integer> q, int K, int count) {
        while(!q.isEmpty()){
            int index = q.poll();

            for (int i = index-K; i <= index+K ; i++) {
                if(i>=0 && i<N && benches[i]=='H' && !isSelected[i]){
                    isSelected[i] = true;
                    count++;
                    break;
                }
            }

        }

        max = count;
    }


    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        benches = new char[N];
        String bench = br.readLine();

        for (int i = 0; i < bench.length(); i++) {
            benches[i] = bench.charAt(i);
        }

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < N; i++) {
            if(benches[i] == 'P') {
                queue.add(i);
            }
        }

        isSelected = new boolean[N];
        max = Integer.MIN_VALUE;
        select(queue, K, 0);


        System.out.println(max);


    }
}