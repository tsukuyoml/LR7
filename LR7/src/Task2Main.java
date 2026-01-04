class SuperClassTask2 {
    private String text;

    public SuperClassTask2(String text) {
        this.text = text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getLength() {
        return text.length();
    }

    public String getText() {
        return text;
    }
}

class SubClassTask2 extends SuperClassTask2 {
    public int number;

    public SubClassTask2(String text, int number) {
        super(text);
        this.number = number;
    }

    public void setField() {
        setText("");
        number = 0;
    }

    public void setField(String text) {
        setText(text);
    }

    public void setField(int number) {
        this.number = number;
    }

    public void setField(String text, int number) {
        setText(text);
        this.number = number;
    }

    @Override
    public String toString() {
        return "Class: SubClassTask2, text = " + getText() + ", number = " + number;
    }
}

public class Task2Main {
    public static void main(String[] args) {
        SubClassTask2 obj = new SubClassTask2("Test", 10);
        System.out.println(obj);
        System.out.println("Length: " + obj.getLength());

        obj.setField("NewText", 99);
        System.out.println(obj);
    }
}