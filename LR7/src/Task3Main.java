class FirstClass {
    public int intField;

    public FirstClass(int value) {
        this.intField = value;
    }

    public void setField(int value) {
        this.intField = value;
    }

    @Override
    public String toString() {
        return "Class: FirstClass, intField = " + intField;
    }
}

class SecondClass extends FirstClass {
    public char charField;

    public SecondClass(int intValue, char charValue) {
        super(intValue);
        this.charField = charValue;
    }

    // Перегрузка метода
    public void setField(int intValue, char charValue) {
        super.setField(intValue);
        this.charField = charValue;
    }

    @Override
    public String toString() {
        return "Class: SecondClass, intField = " + intField + ", charField = " + charField;
    }
}

class ThirdClass extends SecondClass {
    public String textField;

    public ThirdClass(int intValue, char charValue, String textValue) {
        super(intValue, charValue);
        this.textField = textValue;
    }

    // Перегрузка метода
    public void setField(int intValue, char charValue, String textValue) {
        super.setField(intValue, charValue);
        this.textField = textValue;
    }

    @Override
    public String toString() {
        return "Class: ThirdClass, intField = " + intField +
                ", charField = " + charField +
                ", textField = " + textField;
    }
}

public class Task3Main {
    public static void main(String[] args) {
        FirstClass obj1 = new FirstClass(5);
        SecondClass obj2 = new SecondClass(10, 'A');
        ThirdClass obj3 = new ThirdClass(15, 'B', "Hello");

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
    }
}