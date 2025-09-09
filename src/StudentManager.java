import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class StudentManager {
    private List<Student> studentList;

    public StudentManager() {
        studentList = new ArrayList<>();
    }

    private String assignGrade(double score) {
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else if (score >= 60) return "D";
        else if (score >= 50) return "E";
        else return "F";
    }

    public void addStudent(String name, double score) {
        var student = new Student(name, score, assignGrade(score));
        studentList.add(student);
        System.out.println("Adding: " + name + " - " + score);
    }

    public void printAllStudents() {
        for (var student : studentList)
            System.out.println(student);
    }

    public int getStudentCount(){
        return studentList.size();
    }

    public Student findTopPerformer(){
        if (studentList.isEmpty())
            return null;
        Student topStudent = studentList.get(0);
        for (Student student : studentList) {
            if (student.getScore() > topStudent.getScore()) {
                topStudent = student;
            }
        }
        return topStudent;
    }

    public double calculateAverageScore() {
        if (studentList.isEmpty())
            return 0;
        double total = 0;
        for (Student student : studentList) {
            total += student.getScore();
        }
        double average = total / studentList.size();
        System.out.println("Total: " + total + ", Count: " + studentList.size());

        return average;
    }


    public Student findLowestPerformer() {
        if (studentList.isEmpty())
            return null;
        Student lowestStudent = studentList.get(0);
        for (Student student : studentList) {
            if (student.getScore() < lowestStudent.getScore()) {
                lowestStudent = student;
            }
        }
        return lowestStudent;
    }

    public void saveToFile(String filename) {
        try (var writer = new FileWriter(filename)) {
            for (Student student : studentList) {
                writer.write(student.getName() + "," + student.getScore() + "," + student.getGrade() + "\n");
            }
            System.out.println("Student data saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    double score = Double.parseDouble(parts[1]);
                    String grade  = parts[2];
                    studentList.add(new Student(name,score,grade));
                }
            }
            System.out.println("Loaded students from " + filename);
        }
        catch (IOException e){
            System.out.println("No previous data found or error loading file.");
        }
    }

}
