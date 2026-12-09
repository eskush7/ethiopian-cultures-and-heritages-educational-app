package src;

import java.util.ArrayList;
import java.util.List;

public abstract class CulturalItem implements Learnable {

    protected String name;
    protected String description;
    protected String imagePath;
    protected String subcategory;
    protected List<String[]> qaPairs   = new ArrayList<>();

    public CulturalItem(String name, String description, String imagePath, String subcategory) {
        this.name        = name;
        this.description = description;
        this.imagePath   = imagePath;
        this.subcategory = subcategory;
    }

    public void addQA(String question, String answer) {
        qaPairs.add(new String[]{question, answer});
    }

    public List<String[]>      getQaPairs()    { return qaPairs; }
    public String getName()        { return name; }
    public String getDescription() { return description; }
    public String getImagePath()   { return imagePath; }
    public String getSubcategory() { return subcategory; }

    // Quiz question used by category-level quizzes (see DataStore's
    // get*Quiz() methods). Quizzes are no longer attached to a single item —
    // each category has one combined quiz covering all of its items instead.
    public static class QuizQuestion {
        public final String question;
        public final String correctAnswer;
        public final String[] options;
        public QuizQuestion(String q, String correct, String[] opts) {
            this.question = q; this.correctAnswer = correct; this.options = opts;
        }
    }
}
