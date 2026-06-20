package queue;
import java.util.LinkedList;
import java.util.Queue;

public class even {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        System.out.println(que);
        while(!que.isEmpty()){
            int temp = que.remove();
            if(temp%2==0){
                System.out.print(temp + ",");
            }
            else{
                que.add(temp);
            }
        }
    }
}
