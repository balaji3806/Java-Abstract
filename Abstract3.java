package DAY6;
class Question {
    final int marks = 10;
    String question = "What is Java?";

    void display() {
        System.out.println("Question: " + question);
        System.out.println("Marks: " + marks);
    }
}

class MCQ extends Question {
    void evaluate() {
        System.out.println("MCQ Answer Evaluated");
    }
}

class Descriptive extends Question {
    void evaluate() {
        System.out.println("Descriptive Answer Evaluated");
    }
}

public class Abstract3 {
    public static void main(String[] args) {

        MCQ m = new MCQ();
        Descriptive d = new Descriptive();

        System.out.println("MCQ Question");
        m.display();
        m.evaluate();

        System.out.println();

        System.out.println("Descriptive Question");
        d.display();
        d.evaluate();
    }
}
