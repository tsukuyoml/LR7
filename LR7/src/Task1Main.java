public class Task1Main {
    public static void main(String[] args) {
        SuperClassTask1 superObj = new SuperClassTask1("Hello");
        System.out.println(superObj);

        SubClassTask1 subObj1 = new SubClassTask1("World");
        System.out.println(subObj1);

        SubClassTask1 subObj2 = new SubClassTask1("Hello", "World");
        System.out.println(subObj2);
    }
}
