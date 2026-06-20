package queue;

public class circularqueue {
    public static class queue{
        int f = -1;
        int r= -1;
        int size = 0;
        int arr[] = new int[5];
        public void add(int val){
            if(size == arr.length){
                System.out.println("queue is full");
                return;
            }else if(size==0){
                f = r = 0;
                arr[r] = val;
            }
            else if(r == arr.length-1 && f!=0){
                r = 0;
                arr[r] = val;
            }
            else{
                r++;
                arr[r] = val;
            }
            size++;
        }
        public void remove(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            if(f==arr.length-1){
                f=0;
            }else{
                f++;
            }
            size--;
        }
        public void peek(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            System.out.println(arr[f]);
        }
        public void display(){
            if(size==0){
                System.out.println("queue is empty");
                return;
            }
            for(int i=0;i<size;i++){
                int idx = (f+i)%arr.length;
                System.out.print(arr[idx] + ",");
            }
        }
    }
    public static void main(String[] args) {
        queue que = new queue();
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        que.display();
        System.out.println();
        que.peek();
        que.remove();
        que.display();
        
    }
}
