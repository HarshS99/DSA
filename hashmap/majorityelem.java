package hashmap;

// import java.util.HashMap;

// public class majorityelem {
//     public static void main(String[] args) {
//         int[] arr = {2, 2, 1, 1, 1, 2, 2};
//         System.out.println(majorityElement(arr));
//     }
//     public static int majorityElement(int[] nums) {
//         java.util.HashMap<Integer, Integer> map = new java.util.HashMap<>();
//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }
//         int majority = nums[0];
//         for (int key : map.keySet()) {
//             if (map.get(key) > map.get(majority)/3) {
//                 majority = key;
//             }
//         }
//         return majority;
//     }
// }

class majorityelem{
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        int majority = nums[0];
        for(int key:mp.keySet()){
            if(mp.get(k))
        }
    }
}