import java.util.Scanner;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    // Constructor
    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void displayQuestion() {
        System.out.println("\n" + question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

class Quiz {
    Question[] questions;
    int score = 0;

    // Constructor
    public Quiz(Question[] questions) {
        this.questions = questions;
    }

    public void startQuiz() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to Online Quiz Application =====");

        for (int i = 0; i < questions.length; i++) {
            questions[i].displayQuestion();
            System.out.print("Enter your answer (1-4): ");
            int userAnswer = sc.nextInt();

            if (questions[i].checkAnswer(userAnswer)) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        displayResult();
        sc.close();
    }

    public void displayResult() {
        System.out.println("\n===== Quiz Finished =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        if (score == questions.length) {
            System.out.println("Excellent Performance!");
        } else if (score >= questions.length / 2) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }
    }
}

public class OnlineQuizApp {
    public static void main(String[] args) {

        // Creating Questions using Constructor
        Question q1 = new Question(
                "Which language is used for Android Development?",
                new String[]{"Java", "Python", "C++", "HTML"},
                1
        );

        Question q2 = new Question(
                "Who is known as the father of Java?",
                new String[]{"Dennis Ritchie", "James Gosling", "Bjarne Stroustrup", "Guido van Rossum"},
                2
        );

        Question q3 = new Question(
                "Which data structure uses LIFO?",
                new String[]{"Queue", "Stack", "Array", "Linked List"},
                2
        );

        Question q4 = new Question(
                "Which company developed Java?",
                new String[]{"Microsoft", "Apple", "Sun Microsystems", "Google"},
                3
        );

        Question[] questions = {q1, q2, q3, q4};

        // Creating Quiz object using Constructor
        Quiz quiz = new Quiz(questions);
        quiz.startQuiz();
    }
}
