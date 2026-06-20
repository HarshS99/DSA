package queue;

public class arrayimple{
    public static class queue{
        int f = -1;
        int r= -1;
        int size = 0;
        int arr[] = new int[5];
        public void main(int val){
            if(r==arr.length-1){
                System.out.println("queue is full");
                return;
            }
            if(f==-1 && r==-1){
                f = r = 0;
                arr[r] = val;
            }
            else{
                r++;
                arr[r] = val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            int val = arr[f++];
            size--;
            return val;
        }
        public void  peek(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            System.out.println(arr[f]);
        }
        public void poll(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            f++;
            size--;
        }public void display(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            for(int i=f;i<=r;i++){
                System.out.print(arr[i] + ",");
            }
        }
    }
    public static void main(String[] args) {
        queue que = new queue();
        que.main(1);
        que.main(2);
        que.main(3);
        que.main(4);
        que.main(5);
        que.main(6);
        que.peek();
        que.remove();
        que.peek();
        que.poll();
        que.display();
    }
}
