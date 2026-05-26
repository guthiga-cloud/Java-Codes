// MeanCalculator.java
public class MeanCalculator {
    public static void main(String[] args) {
        // 8 subject marks
        int[] marks = {85, 90, 78, 92, 88, 76, 95, 89};
        String[] subjects = {"Math", "Science", "English", "History", 
                            "Geography", "Computer", "Physics", "Chemistry"};
        
        System.out.println("=== SUBJECT MARKS ===");
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
            sum += marks[i];
        }
        
        double mean = (double) sum / marks.length;
        System.out.println("\nTotal Marks: " + sum);
        System.out.println("Number of Subjects: " + marks.length);
        System.out.printf("Mean (Average) Marks: %.2f\n", mean);
        
        // Grade calculation
        char grade;
        if (mean >= 90) grade = 'A';
        else if (mean >= 80) grade = 'B';
        else if (mean >= 70) grade = 'C';
        else if (mean >= 60) grade = 'D';
        else grade = 'F';
        
        System.out.println("Grade: " + grade);
    }
}
