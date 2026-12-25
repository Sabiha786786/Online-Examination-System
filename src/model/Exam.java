
package model;

public class Exam {

    private int examId;
    private String examName;
    private int durationMinutes;
    private int totalQuestions;

    public Exam(int examId, String examName, int durationMinutes, int totalQuestions) {
        this.examId = examId;
        this.examName = examName;
        this.durationMinutes = durationMinutes;
        this.totalQuestions = totalQuestions;
    }

    public int getExamId() {
        return examId;
    }

    public String getExamName() {
        return examName;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void displayExam() {
        System.out.println("Exam ID: " + examId);
        System.out.println("Exam Name: " + examName);
        System.out.println("Duration: " + durationMinutes + " minutes");
        System.out.println("Total Questions: " + totalQuestions);
        System.out.println("-----------------------------");
    }
}
