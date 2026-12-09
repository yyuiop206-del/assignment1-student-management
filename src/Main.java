public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Aliya Nurlan", "S101", "Computer Science");
        Student s2 = new Student("Timur Kasymov", "S102", "Information Systems");
        Student s3 = new Student("Dana Serik", "S103", "Software Engineering");
        Student s4 = new Student("Maksat Omarov", "S104", "Data Science");
        Student s5 = new Student("Aruzhan Bekova", "S105", "Cybersecurity");

        s1.updateGPA(3.85);
        s1.addCredits(24);

        s2.updateGPA(3.20);
        s2.addCredits(18);

        s3.updateGPA(3.92);
        s3.addCredits(30);

        s4.updateGPA(2.95);
        s4.addCredits(15);

        s5.updateGPA(3.60);
        s5.addCredits(21);

        System.out.println("=== Students ===");
        Student[] roster = {s1, s2, s3, s4, s5};
        for (Student s : roster) {
            System.out.println(s);
        }

        Course oopCourse = new Course("Object-Oriented Programming", "Dr. K. Akhmetov", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);

        System.out.println("\n=== Course Summary ===");
        System.out.println(oopCourse);
        System.out.printf("Course Average GPA: %.2f%n", oopCourse.courseAverageGPA());
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== Array Processing (5+ Students) ===");
        System.out.println("Top GPA Student: " + getTopStudent(roster));
        System.out.println("Honors Students Count: " + countHonors(roster));
        System.out.println("Total Credits Earned: " + totalCredits(roster));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (Student s : arr) {
            if (s != null) {
                sum += s.getCredits();
            }
        }
        return sum;
    }
}
