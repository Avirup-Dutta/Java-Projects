import java.util.Scanner;
import java.util.Arrays;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    static int studentCount = 0;
    static String[] studentName = new String[100];
    static int[] studentRoll = new int[100];
    static String[] headers = {"St ID", "Bangla", "English", "G.Math", "Religion", "Science", "History"};
    static int[][] marks = new int[100][6];
    static int[] marksUpdateCounter = new int[100];

    public static void main(String[] args){

        System.out.println("-------------------------------------------------");
        System.out.println("|Welcome to the Student Result Management System|");
        System.out.println("-------------------------------------------------");

        boolean running = true;

        for(int[] rows : marks){
            Arrays.fill(rows, 0);
        }
        Arrays.fill(marksUpdateCounter, 0);

        while(running) {
            System.out.println("Here are your options below:");
            System.out.println("1. Add Student");
            System.out.println("2. Update Marks");
            System.out.println("3. Modify Marks");
            System.out.println("4. Display All Students Marks");
            System.out.println("5. Search Student");
            System.out.println("6. Calculate Result");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: {
                    addStudent();
                    break;
                }
                case 2: {
                    updateMark();
                    break;
                }
                case 3: {
                    modifyMarks();
                    break;
                }
                case 4: {
                    displayAllStudentMarks();
                    break;
                }
                case 5: {
                    int index = searchStudent();
                    if(index > -1) {
                        showMarkSheetHeaders();
                        showMarkSheet(index);
                    }
                    else System.out.println("The roll number you entered doesn't exist!");
                    break;
                }
                case 6: {
                    calculateResult();
                    break;
                }
                case 7: {
                    System.out.print("Do you really want to terminate the program?(Y/N): ");
                    char ch = scanner.next().charAt(0);
                    scanner.nextLine();

                    if(ch == 'Y') {
                        running = false;
                        System.out.println("----------------------------------");
                        System.out.println("|Thank you for using the system. |");
                        System.out.println("|Program terminated successfully.|");
                        System.out.println("----------------------------------");
                    }
                    break;
                }
                default: {
                    System.out.println("Enter a valid choice!");
                }
            }
        }

        scanner.close();
    }

    static void calculateResult(){
        int index = searchStudent();
        if(index > -1){
            showMarkSheetHeaders();
            showMarkSheet(index);
            int totalMarks = 0;
            for(int i = 0; i < headers.length - 1; i++) totalMarks += marks[index][i];
            System.out.printf("The total marks of %s is %d\n", studentName[index], totalMarks);
            System.out.printf("The Average mark of %s is %d\n", studentName[index], totalMarks / 6);
        }
        else System.out.println("The roll number you entered doesn't exist!");
        System.out.println();
    }

    static void modifyMarks(){
        int index = searchStudent();
        if(index > -1 && marksUpdateCounter[index] < 2){
            showMarkSheetHeaders();
            showMarkSheet(index);
            System.out.print("Enter name of the subject you want to modify: ");
            String subject = scanner.nextLine();
            int subjectIndex = searchSubject(subject);
            if(subjectIndex > -1){
                System.out.printf("Enter the modified marks for the %s: ", headers[subjectIndex]);
                int mark = scanner.nextInt();
                if(mark >= 0 && mark <= 100) marks[index][subjectIndex - 1] = mark;
                else{
                    System.out.printf("Enter the valid marks(0 - 100) for %s: ", headers[index]);
                    marks[index][subjectIndex - 1] = scanner.nextInt();
                }
                marksUpdateCounter[index]++;
                System.out.println("Marks have been modified!");
                showMarkSheetHeaders();
                showMarkSheet(index);
            }
            else System.out.println("The subject you entered doesn't exist!");
        }
        else System.out.println("The roll number you entered doesn't exist or the marks have been updated for the student twice!");
    }

    static void addStudent(){
        if(studentCount < 100) {
            System.out.print("Enter the student name: ");
            studentName[studentCount] = scanner.nextLine();
            System.out.printf("Enter %s's Roll Number: ", studentName[studentCount]);
            studentRoll[studentCount] = scanner.nextInt();

            studentCount++;
        }
        else System.out.println("Maximum number of students enrolled! No more enrollments are being done!");
    }

    static void updateMark(){
        int index = searchStudent();
        if(index > -1){
            addMarks(index);
            marksUpdateCounter[index]++;
        }
        else System.out.println("The roll number you entered doesn't exist!");
    }

    static void addMarks(int index){
        for(int i = 1; i < headers.length; i++){
            System.out.printf("Enter the marks for %s: ", headers[i]);
            int mark = scanner.nextInt();
            if(mark >= 0 && mark <= 100) marks[index][i - 1] = mark;
            else{
                System.out.printf("Enter the valid marks(0 - 100) for %s: ", headers[i]);
                marks[index][i - 1] = scanner.nextInt();
            }
        }

        showMarkSheetHeaders();
        showMarkSheet(index);

        System.out.println("Marks updated successfully!\n");
    }

    static void showMarkSheetHeaders(){
        for(int i = 0; i < 78; i++) System.out.print("-");
        System.out.println();
        System.out.print("|");
        for(int i = 0; i < headers.length; i++){
            System.out.printf("%9s |", headers[i]);
        }
        System.out.println();
        for(int i = 0; i < 78; i++) System.out.print("-");
        System.out.println();
    }

    static void showMarkSheet(int index){
        System.out.printf("|%9d |", studentRoll[index]);
        for(int j = 0; j < 6; j++) {
            System.out.printf("%9d |", marks[index][j]);
        }
        System.out.println();
        for(int j = 0; j < 78; j++) System.out.print("-");
        System.out.println();
    }

    static void displayAllStudentMarks(){
        showMarkSheetHeaders();
        for(int i = 0; i < studentCount; i++){
            showMarkSheet(i);
        }
        System.out.println();
    }

    static int searchStudent(){
        System.out.print("Enter the roll of the student: ");
        int rollNumber = scanner.nextInt();
        scanner.nextLine();
        for(int i = 0; i <= studentCount; i++){
            if(studentRoll[i] == rollNumber) return i;
        }

        return -1;
    }

    static int searchSubject(String subject){
        for(int i = 1; i < headers.length; i++){
            if(headers[i].equals(subject)) return i;
        }

        return -1;
    }
}
