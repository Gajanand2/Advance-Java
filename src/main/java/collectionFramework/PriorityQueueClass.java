package collectionFramework;
//Not written properly just to understand concept

import java.util.PriorityQueue;
import java.util.Comparator;

public class PriorityQueueClass {

    public static void main(String[] args) {

        // Create a priority queue with a comparator (smaller grade comes first)
        PriorityQueue<Student> q = new PriorityQueue<>(new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Character.compare(s1.getGrade(), s2.getGrade());
            }
        });

        // Add some students
        q.add(new Student("Alice", 'B'));
        q.add(new Student("Bob", 'A'));
        q.add(new Student("Charlie", 'C'));

        // Print students in priority order
        while (!q.isEmpty()) {
            Student s = q.poll();
            System.out.println(s.getName() + " - " + s.getGrade());
        }
    }

    // Inner class for Student
    private static class Student {
        private final String name;
        private final char grade;

        public Student(String name, char grade) {
            this.name = name;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public char getGrade() {
            return grade;
        }
    }
}
