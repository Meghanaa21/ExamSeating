import java.io.*;
import java.util.*;

class Student {
    String name;
    String subject;
    Student(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }
}

class Hall {
    String name;
    int rows, cols;
    Student[][] seats;
    Hall(String name, int rows, int cols) {
        this.name = name;
        this.rows = rows;
        this.cols = cols;
        this.seats = new Student[rows][cols];
    }
    boolean placeStudent(Student s, int r, int c) {
        if (seats[r][c] != null) return false;
        if (r > 0 && seats[r-1][c] != null && seats[r-1][c].subject.equals(s.subject)) return false;
        if (c > 0 && seats[r][c-1] != null && seats[r][c-1].subject.equals(s.subject)) return false;
        if (r < rows-1 && seats[r+1][c] != null && seats[r+1][c].subject.equals(s.subject)) return false;
        if (c < cols-1 && seats[r][c+1] != null && seats[r][c+1].subject.equals(s.subject)) return false;
        seats[r][c] = s;
        return true;
    }
    void print(PrintWriter out) {
        out.println(name + " (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (seats[i][j] != null) out.print(seats[i][j].name + "(" + seats[i][j].subject + ")\t");
                else out.print("[Empty]\t");
            }
            out.println();
        }
        out.println("-------------------");
    }
}

public class ExamSeating {
    public static void main(String[] args) throws Exception {
        List<Student> students = loadStudents("students.txt");
        List<Hall> halls = Arrays.asList(new Hall("Hall 1", 3, 3), new Hall("Hall 2", 2, 2));
        allocate(students, halls);
        saveSeating(halls, "seating_output.txt");
        System.out.println("Seating arrangement saved in seating_output.txt");
    }

    static List<Student> loadStudents(String file) throws Exception {
        List<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(new File(file));
        while (sc.hasNext()) list.add(new Student(sc.next(), sc.next()));
        sc.close();
        return list;
    }

    static void allocate(List<Student> students, List<Hall> halls) {
        int idx = 0;
        for (Student s : students) {
            boolean placed = false;
            while (!placed && idx < halls.size()) {
                Hall h = halls.get(idx);
                for (int i = 0; i < h.rows && !placed; i++) {
                    for (int j = 0; j < h.cols && !placed; j++) {
                        if (h.placeStudent(s, i, j)) placed = true;
                    }
                }
                if (!placed) idx++;
            }
        }
    }

    static void saveSeating(List<Hall> halls, String file) throws Exception {
        PrintWriter out = new PrintWriter(new FileWriter(file));
        for (Hall h : halls) h.print(out);
        out.close();
    }
}
