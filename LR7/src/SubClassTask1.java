
public class SubClassTask1 extends SuperClassTask1 {
    private String additionalText;

    public SubClassTask1(String text) {
        super(text);
    }

    public SubClassTask1(String text, String additionalText) {
        super(text);
        this.additionalText = additionalText;
    }

    @Override
    public String toString() {
        return "Class: SubClassTask1, text = " + getText() + ", additionalText = " + additionalText;
    }

    public String getAdditionalText() {
        return additionalText;
    }

    public void setAdditionalText(String additionalText) {
        this.additionalText = additionalText;
    }
}
