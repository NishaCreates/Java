public class StudentsAttendanceTracker {
    public static void main(String[] args) {
        
        String[] students = {"Tom","Sam","Amy"};
        boolean[] attendance = new boolean[students.length];

        attendance[0]=true;
        attendance[1]=true;

        System.out.println("Attendance Status: ");
        for(int i=0;i<students.length;i++){
            String status = attendance[i] ? "Present" : "Absent";
            System.out.println(students[i] + " : " + status);
        }
    }
}
