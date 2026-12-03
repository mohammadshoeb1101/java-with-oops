
class StudentAttendance {

    private final String studentID;
    private final String name;
    private final int totalLectures;
    private final int attendedLectures;
    private final boolean medicalLeaveApproved;

    // Constructor
    public StudentAttendance(String studentID, String name, int totalLectures, int attendedLectures, boolean medicalLeaveApproved) {
        this.studentID = studentID;
        this.name = name;
        this.totalLectures = totalLectures;
        this.attendedLectures = attendedLectures;
        this.medicalLeaveApproved = medicalLeaveApproved;
    }

    // Calculate Attendance Percentage
    public double calculateAttendancePercentage() {

        if (totalLectures == 0) {
            return 0.0;
        }

        return (attendedLectures * 100.0) / totalLectures;
    }

    // Check Exam Eligibility
    public boolean isExamEligible() {

        double attendance = calculateAttendancePercentage();

        if (medicalLeaveApproved) {

            if (attendance >= 65) {
                return true;
            }

        } else {

            if (attendance >= 75) {
                return true;
            }
        }

        return false;
    }

    // Display Attendance Report
    public void displayAttendanceReport() {

        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Total Lectures: " + totalLectures);
        System.out.println("Attended Lectures: " + attendedLectures);

        System.out.println("Attendance: " + calculateAttendancePercentage() + "%");

        System.out.println("Medical Leave Approved: " + medicalLeaveApproved);

        if (isExamEligible()) {
            System.out.println("Status: Eligible");
        } else {
            System.out.println("Status: Not Eligible");
        }
    }

    // Getters
    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public int getTotalLectures() {
        return totalLectures;
    }

    public int getAttendedLectures() {
        return attendedLectures;
    }

    public boolean getMedicalLeaveApproved() {
        return medicalLeaveApproved;
    }
}


// Main Class
public class AttendanceEligibilitySystem {

    public static void main(String[] args) {

        // Create Student Objects

        StudentAttendance s1 = new StudentAttendance("101", "Ali", 100, 80, false);

        StudentAttendance s2 = new StudentAttendance("102", "Ahmed", 100, 70, true);

        StudentAttendance s3 = new StudentAttendance("103", "Usman", 100, 60, false);

        StudentAttendance s4 = new StudentAttendance("104", "Hamza", 100, 68, true);


        // Store Students in Array

        StudentAttendance[] students = {s1, s2, s3, s4};


        // Display All Student Reports

        System.out.println("===== ALL STUDENT REPORTS =====");

        for (int i = 0; i < students.length; i++) {

            System.out.println("\n-------------------------");

            students[i].displayAttendanceReport();
        }


        // Display Eligible Students

        System.out.println("\n===== ELIGIBLE STUDENTS =====");

        for (int i = 0; i < students.length; i++) {

            if (students[i].isExamEligible()) {

                System.out.println(students[i].getName());
            }
        }


        // Display Not Eligible Students

        System.out.println("\n===== NOT ELIGIBLE STUDENTS =====");

        for (int i = 0; i < students.length; i++) {

            if (!students[i].isExamEligible()) {

                System.out.println(students[i].getName());
            }
        }
    }
}
