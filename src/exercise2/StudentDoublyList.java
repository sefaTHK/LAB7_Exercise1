package exercise2;

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }


    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;

        while (current != null &&
                current.data.studentId != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node min = current;
            Node temp = current.next;

            while (temp != null) {
                if (temp.data.grade < min.data.grade) {
                    min = temp;
                }

                temp = temp.next;
            }

            Student swap = current.data;
            current.data = min.data;
            min.data = swap;

            current = current.next;
        }
    }

    public void insertionSort() {
        Node current = head;

        if (current == null) {
            return;
        }

        current = current.next;

        while (current != null) {
            Node temp = current;

            while (temp.prev != null &&
                    temp.data.grade < temp.prev.data.grade) {

                Student swap = temp.data;
                temp.data = temp.prev.data;
                temp.prev.data = swap;

                temp = temp.prev;
            }

            current = current.next;
        }
    }
}
