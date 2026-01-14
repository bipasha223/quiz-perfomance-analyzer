import java.util.Scanner;

public class QuizAnalyzer {

    static String[] questions;
    static String[][] options;
    static char[] correctAnswers;
    static char[] userAnswers;
    static String[] topics;

    static int totalQuestions;
    static int score;

    // Initialize quiz data
    static void initializeQuestions() {
        totalQuestions = 3;

        questions = new String[totalQuestions];
        options = new String[totalQuestions][4];
        correctAnswers = new char[totalQuestions];
        userAnswers = new char[totalQuestions];
        topics = new String[totalQuestions];

        questions[0] = "What is the size of int in Java?";
        options[0][0] = "2 bytes";
        options[0][1] = "4 bytes";
        options[0][2] = "8 bytes";
        options[0][3] = "Depends on OS";
        correctAnswers[0] = 'B';
        topics[0] = "Java Basics";

        questions[1] = "Which data structure uses FIFO?";
        options[1][0] = "Stack";
        options[1][1] = "Queue";
        options[1][2] = "Tree";
        options[1][3] = "Graph";
        correctAnswers[1] = 'B';
        topics[1] = "Data Structures";

        questions[2] = "Which keyword is used to inherit a class in Java?";
        options[2][0] = "this";
        options[2][1] = "super";
        options[2][2] = "extends";
        options[2][3] = "implements";
        correctAnswers[2] = 'C';
        topics[2] = "OOP";
    }

    // Conduct quiz
    static void startQuiz() {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < totalQuestions; i++) {
            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            System.out.println("A. " + options[i][0]);
            System.out.println("B. " + options[i][1]);
            System.out.println("C. " + options[i][2]);
            System.out.println("D. " + options[i][3]);

            System.out.print("Enter your answer (A/B/C/D): ");
            userAnswers[i] = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswers[i] == correctAnswers[i]) {
                score++;
            }
        }
    }

    // Show score
    static void analyzePerformance() {
        System.out.println("\n===== RESULT =====");
        System.out.println("Score: " + score + " / " + totalQuestions);
    }

    // Identify weak areas
    static void identifyWeakAreas() {
        System.out.println("\n===== WEAK AREAS =====");
        boolean found = false;

        for (int i = 0; i < totalQuestions; i++) {
            if (userAnswers[i] != correctAnswers[i]) {
                System.out.println("• " + topics[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No weak areas detected. Great job!");
        }
    }

    // Main method (START POINT)
    public static void main(String[] args) {
        System.out.println("Quiz Analyzer started");

        initializeQuestions();
        startQuiz();
        analyzePerformance();
        identifyWeakAreas();
    }
}
