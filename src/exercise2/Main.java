
package exercise2;

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();


        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");

        Student student = waitingQueue.dequeue();
        student.grade = 80;
        studentList.updateGrade(student.studentId, 80);
        System.out.println(student.name + " graded: " + student.grade);

        student = waitingQueue.dequeue();
        student.grade = 95;
        studentList.updateGrade(student.studentId, 95);
        System.out.println(student.name + " graded: " + student.grade);

        student = waitingQueue.dequeue();
        student.grade = 65;
        studentList.updateGrade(student.studentId, 65);
        System.out.println(student.name + " graded: " + student.grade);

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");

        Student found = studentList.search(24444004);

        if (found != null) {
            System.out.println("Student found: " + found);
        }

        System.out.println("\n--- Delete Student ---");

        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        }

        studentList.displayForward();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }
}
