class SuperClassTask5 {
    private String text;

    public SuperClassTask5(String text) {
        this.text = text;
    }

    public void display() {
        System.out.println("Class: " + this.getClass().getSimpleName() + ", text = " + text);
    }
}

class SubClass1Task5 extends SuperClassTask5 {
    protected int number;

    public SubClass1Task5(String text, int number) {
        super(text);
        this.number = number;
    }

    @Override
    public void display() {
        System.out.println("Class: " + this.getClass().getSimpleName() +
                ", text = " + "***hidden***" +
                ", number = " + number);
    }
}

class SubClass2Task5 extends SuperClassTask5 {
    protected char symbol;

    public SubClass2Task5(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }

    @Override
    public void display() {
        System.out.println("Class: " + this.getClass().getSimpleName() +
                ", text = " + "***hidden***" +
                ", symbol = " + symbol);
    }
}

public class Task5Main {
    public static void main(String[] args) {
        SuperClassTask5 superObj = new SuperClassTask5("SuperText");
        SubClass1Task5 sub1 = new SubClass1Task5("Text1", 123);
        SubClass2Task5 sub2 = new SubClass2Task5("Text2", 'Z');

        superObj.display();
        sub1.display();
        sub2.display();

        // Вызов через ссылку суперкласса
        SuperClassTask5 ref;
        ref = sub1;
        ref.display(); // Полиморфизм

        ref = sub2;
        ref.display();
    }
}