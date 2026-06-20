package Greedy;

public class chocolaproblem {
    public static void main(String[] args) {
        int n = 4  , m = 6;
        Integer costver[] = {2,1,3,1,4};
        Integer costhor[] = {4,1,2};
        java.util.Arrays.sort(costver, (a, b) -> b - a);
        java.util.Arrays.sort(costhor, (a, b) -> b - a);
        int h = 0 , v = 0 ;
        int hp = 1 , vp = 1 ;
        int cost = 0;
        while(h<costhor.length && v<costver.length){
            if(costhor[h] > costver[v]){
                cost += costhor[h] * (vp);
                hp++;
                h++;
            }
            else{
                cost += costver[v] * (hp);
                v++;
                vp++;
            }
        }
        while(h<costhor.length){
            cost += costhor[h] * (vp);
            h++;
            hp++;
        }
        while(v<costver.length){
            cost += costver[v] * (hp);
            v++;
            vp++;
        }
        System.out.println("Minimum cost: " + cost);
    }
}
