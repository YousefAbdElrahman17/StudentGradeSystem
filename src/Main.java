import java.util.Scanner;

public class Main{

    static Scanner in = new Scanner(System.in);


    public static void main(String[] args) {

        // --------- Student ---------
        String[] students = new String[1];
        System.out.println("Enter students names");
        for(int i=0; i<students.length; i++){
            System.out.print("Student("+ (i+1) +"): ");
            students[i] = in.nextLine();
        }

        // ---------- Grades ---------
        float[][] grades = new float[students.length][3];
        System.out.println("Enter subjects's grades for every student");
        for(int i=0; i<grades.length; i++){
            System.out.println("Student("+(i+1)+"): ");
            for(int j=0; j<grades[i].length; j++){
                System.out.print("Subject("+(j+1)+"): ");
                float check = Float.parseFloat(in.nextLine());
                if(check<=100 && check>=0){
                    grades[i][j] = check;
                }
                else{
                    System.out.println("Invalid grade.");
                    j--;
                }
            }
        }

        //-------- Menu ---------
        menu:
        while (true) {
            System.out.print(""" 
                    ========= Students grade system =========
                    1. Show All Students names.
                    2. Show all Students grades in each subject.
                    3. Search Student by name.
                    4. Count Passed Students.
                    5. Display average for each subject.
                    6. Display highest grade in each subject.
                    0. Exit
                    =======================
                    """);
            System.out.print(": ");
            int choice = Integer.parseInt(in.nextLine());
            switch (choice) {
                case 1 -> showAllStudents(students);
                case 2 -> showAllStudentsGrades(grades);
                case 3 -> searchStudent(students, grades);
//                case 4 -> countPassed();
//                case 5 -> displaySubjectsAverage();
//                case 6 -> displaySubjectsHighestGrade();
                case 0 -> {
                    exit();
                    break menu;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public static void showAllStudents(String[] students){
        for(int i=0; i< students.length; i++){
            System.out.println("Student("+(i+1)+"): "+ students[i]);
        }
    }

    public static void showAllStudentsGrades(float[][] grades){
        char gradeLetter = 'O';
        //for(int i=0; i<students.length; i++){
            for(int j=0; j<grades.length; j++){
                System.out.println("Student("+(j+1)+"): ");
                for(int k=0; k<grades[j].length; k++){
                    if(grades[j][k]>=85){
                        gradeLetter = 'A';
                    }
                    else if(grades[j][k]>=75){
                        gradeLetter = 'B';
                    }
                    else if(grades[j][k]>=65){
                        gradeLetter = 'C';
                    }
                    else if(grades[j][k]>=50){
                        gradeLetter = 'D';
                    }
                    else{
                        gradeLetter = 'F';
                    }
                    System.out.print("Subject("+(k+1)+"):"+ grades[j][k] + "("+ gradeLetter +")   ");
                }
                System.out.println();
            }
        //}
    }

    public static void searchStudent(String[] students, float[][] grades){
        boolean notFounded = true;
        System.out.print("Student name: ");
        String search = in.nextLine();
        for(int i=0; i< students.length; i++){
            if(search.equalsIgnoreCase(students[i])) {
                System.out.println("Founded, student number: " + (i + 1) + "\nGrades: ");
                for(int j=0; j<grades[i].length; j++){
                    System.out.println("Subject("+(j+1)+"): "+grades[i][j]);
                    notFounded = false;
                }
            }
        }
        if(notFounded) System.out.println("Not founded.");
    }

    public static void countPassed(String[] students, float[][] grades){
//        int passedStudents = 0;
//            for(int j=0; j<grades.length; j++){
//                for(int k=0; k<grades[j].length; k++){
//
//                }
//            }
//        }
    }

    public static void displaySubjectsAverage(String[] students, float[][] grades){
//        for(int i=0; i<students.length; i++){
//            for(int j=0; j<grades.length; j++){
//                for(int k=0; k<grades[j].length; k++){
//                   if(grades[j][k]>=highestGrade){
//                       highestGrade = grades[j][k];
//                    }
//                }
//            }
        }

    public static void displaySubjectsHighestGrade(String[] students, float[][] grades) {
//        float highestGrade1 = 0;
//        float highestGrade2 = 0;
//        float highestGrade3 = 0;
//        for (int i = 0; i < students.length; i++) {
//            for (int j = 0; j < grades.length; j++) {
//                for (int l = 1; l < j) {
//
//                    for (int k = 0; k < grades[j].length; k++) {
//                        if (grades[j][k] >= highestGrade1) {
//                            highestGrade1 = grades[j][k];
//                        }
//                    }
//                }
//            }
//        }
    }

    public static void exit(){
        System.out.println("Thank you.");
    }
}
