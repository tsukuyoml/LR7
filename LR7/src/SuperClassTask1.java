public class SuperClassTask1 {
    private String text;

    public SuperClassTask1(String text) {
        this.text = text;
    }

    public SuperClassTask1() {
        this.text = "";
    }

    @Override
    public String toString() {
        return "Class: SuperClassTask1, text = " + text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

