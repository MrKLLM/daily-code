package chapter5;

import java.util.Scanner;

abstract class Question {
    protected String name;
    protected String[] options;

    public Question() {
    }

    public Question(String name, String[] options) {
        this.name = name;
        this.options = options;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String[] getOptions() {
        return options;
    }

    public void setOptions(String[] options) {
        this.options = options;
    }

    public void display() {
        System.out.println(name.trim());
        if (options != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < options.length; i++) {
                if (i > 0) {
                    sb.append('\t');        
                }
                sb.append(options[i]);
            }
            System.out.println(sb.toString());
        }
    }

    public abstract boolean check(String guess);

    public abstract String getAnswerText();
}

class SingleChoice extends Question {
    private char answer;

    public SingleChoice() {
        super();
    }

    public SingleChoice(String name, String[] options, char answer) {
        super(name, options);
        this.answer = answer;
    }

    public char getAnswer() {
        return answer;
    }

    public void setAnswer(char answer) {
        this.answer = answer;
    }

    @Override
    public boolean check(String guess) {
        if (guess == null || guess.length() != 1) {
            return false;
        }
        return Character.toUpperCase(guess.charAt(0)) == Character.toUpperCase(answer);
    }

    @Override
    public String getAnswerText() {
        return String.valueOf(answer);
    }
}

class MultiChoice extends Question {
    private String answer;

    public MultiChoice() {
        super();
    }

    public MultiChoice(String name, String[] options, String answer) {
        super(name, options);
        this.answer = answer;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public boolean check(String guess) {
        if (guess == null || answer == null) {
            return false;
        }
        String g = guess.toUpperCase();
        String a = answer.toUpperCase();
        if (g.length() != a.length()) {
            return false;
        }
        for (char c : a.toCharArray()) {
            if (g.indexOf(c) < 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String getAnswerText() {
        return answer;
    }
}

public class QuestionDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] questions = new Question[2];
        questions[0] = new MultiChoice(
                "Characteristics of object-oriented program design is",
                new String[] { "A.package", "B.derive", "C.polymorphism", "D.Static" },
                "ABC");
        questions[1] = new SingleChoice(
                "Default value of int type is",
                new String[] { "A.0", "B.1", "C.2", "D.3" },
                'A');

        for (int i = 0; i < questions.length; i++) {
            if (i > 0) {
                System.out.println(); 
            }
            Question q = questions[i];
            q.display();
            System.out.print("Please choose:");
            String guess = sc.hasNext() ? sc.next().trim() : "";
            System.out.println(q.check(guess) ? "OK" : "NO");
        }

        sc.close();
    }
}