import java.io.*;
import java.util.*;
class Chs{
    int row;
    int col;
    int dist;
    public Chs(int row,int col,int dist){
        this.row=row;
        this.col=col;
        this.dist=dist;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        // 입력
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        char[][]maze=new char[n][m];
        for(int i=0; i<n; i++){
            String line=br.readLine().trim();
            for(int j=0; j<m; j++){
                maze[i][j]=line.charAt(j);
            }
        }
        //상,하,좌,우
        int[]dx={-1,1,0,0};
        int[]dy={0,0,-1,1};

        Queue<Chs>q=new ArrayDeque<>();
        boolean[][]visited=new boolean[n][m];
        visited[0][0]=true;
        Chs starter=new Chs(0,0,1);
        q.offer(starter);
        int answer=0;

        while(!q.isEmpty()){
            Chs cur=q.poll();
            if(cur.row==n-1 && cur.col==m-1){
                answer=cur.dist;
            }
            for(int i=0; i<4; i++){
                int curRow=cur.row+dx[i];
                int curCol=cur.col+dy[i];
                if(curRow>=0&&curCol>=0&&curRow<n&&curCol<m){
                    if(maze[curRow][curCol]=='1'&&!visited[curRow][curCol]){
                        visited[curRow][curCol]=true;
                        q.offer(new Chs(curRow,curCol,cur.dist+1));
                    }
                }
            }
        }


        System.out.println(answer);


    }
}
