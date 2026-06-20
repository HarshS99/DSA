package hashmap;

import java.util.LinkedList;

public class hash {
    static class hashcode<K, V>{
        private class node{
            K key;
            V value;
            node next;
            public node(K key, V value) {
                this.key = key;
                this.value = value;
                this.next = null;
            }
        }
        private int size;
        private LinkedList<LinkedList<node>> buckets;
        @SuppressWarnings("unchecked")
        public hashcode() {
            this.size = 0;
            this.buckets = new LinkedList<>();
            for (int i = 0; i < 10; i++) {
                buckets.add(new LinkedList<>());
            }
        }
        public void put(K key, V value) {
            int index = Math.abs(key.hashCode()) % buckets.size();
            LinkedList<node> bucket = buckets.get(index);
            for (node n : bucket) {
                if (n.key.equals(key)) {
                    n.value = value;
                    return;
                }
            }
            bucket.add(new node(key, value));
            size++;
        }
        public V get(K key) {
            int index = Math.abs(key.hashCode()) % buckets.size();
            LinkedList<node> bucket = buckets.get(index);
            for (node n : bucket) {
                if (n.key.equals(key)) {
                    return n.value;
                }
            }
            return null;
        }
        public boolean containsKey(K key) {
            int index = Math.abs(key.hashCode()) % buckets.size();
            LinkedList<node> bucket = buckets.get(index);
            for (node n : bucket) {
                if (n.key.equals(key)) {
                    return true;
                }
            }
            return false;
        }
        public V remove(K key) {
            int index = Math.abs(key.hashCode()) % buckets.size();
            LinkedList<node> bucket = buckets.get(index);
            for (node n : bucket) {
                if (n.key.equals(key)) {
                    V oldValue = n.value;
                    bucket.remove(n);
                    size--;
                    return oldValue;
                }
            }
            return null;
        }
        public int size(){
            return size;
        }
        public boolean isEmpty() {
            return size == 0;
        }
    }
    public static void main(String[] args) {
        hashcode<String, Integer> map = new hashcode<>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("orange", 3);
        System.out.println(map.get("apple"));
        System.out.println(map.containsKey("apple")); 
        System.out.println(map.remove("banana"));
        System.out.println(map.containsKey("banana"));
        System.out.println(map.size());
        System.out.println(map.isEmpty());
    }
}
