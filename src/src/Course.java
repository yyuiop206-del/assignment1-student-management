public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        int validSize = Math.max(0, size);
        this.students = new Student[validSize];
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName.trim();
        }
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor != null && !instructor.trim().isEmpty()) {
            this.instructor = instructor.trim();
        }
    }

    public Student[] getStudents() {
        return students;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Invalid index " + index + " for course " + courseName);
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student top = null;
        for (Student s : students) {
            if (s != null) {
                if (top == null || s.getCredits() > top.getCredits()) {
                    top = s;
                }
            }
        }
        return top;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student s : students) {
            if (s != null) {
                enrolled++;
            }
        }
        return String.format(
            "Course{courseName='%s', instructor='%s', enrolled=%d/%d, avgGPA=%.2f}",
            courseName, instructor, enrolled, students.length, courseAverageGPA()
        );
    }
}
