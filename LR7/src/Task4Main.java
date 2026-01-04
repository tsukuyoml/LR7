class FirstClass4 {
    public char charField;

    public FirstClass4(char ch) {
        this.charField = ch;
    }

    // Конструктор копии
    public FirstClass4(FirstClass4 other) {
        this.charField = other.charField;
    }

    @Override
    public String toString() {
        return "FirstClass4: charField = " + charField;
    }
}

class SecondClass4 extends FirstClass4 {
    public String textField;

    public SecondClass4(char ch, String text) {
        super(ch);
        this.textField = text;
    }

    // Конструктор копии
    public SecondClass4(SecondClass4 other) {
        super(other);
        this.textField = other.textField;
    }

    @Override
    public String toString() {
        return "SecondClass4: charField = " + charField + ", textField = " + textField;
    }
}

class ThirdClass4 extends SecondClass4 {
    public int intField;

    public ThirdClass4(char ch, String text, int num) {
        super(ch, text);
        this.intField = num;
    }

    // Конструктор копии
    public ThirdClass4(ThirdClass4 other) {
        super(other);
        this.intField = other.intField;
    }

    @Override
    public String toString() {
        return "ThirdClass4: charField = " + charField +
                ", textField = " + textField +
                ", intField = " + intField;
    }
}

public class Task4Main {
    public static void main(String[] args) {
        ThirdClass4 obj1 = new ThirdClass4('X', "Original", 100);
        ThirdClass4 obj2 = new ThirdClass4(obj1); // Копия

        System.out.println("Original: " + obj1);
        System.out.println("Copy: " + obj2);
    }
}