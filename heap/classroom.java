package heap;

import java.util.Comparator;
import java.util.PriorityQueue;

public class classroom {

    static class Student implements Comparable<Student> {
        String name;
        int rank;

        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) {
            return this.rank - s2.rank; // Min-heap based on rank
        }
    }
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>();
        pq.add(new Student("Alice", 1));
        pq.add(new Student("Bob", 7));
        pq.add(new Student("Charlie", 3));
        pq.add(new Student("David", 4));
        pq.add(new Student("Eve", 9));

        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name + " " + pq.peek().rank);
            pq.remove();
        }
    }
}