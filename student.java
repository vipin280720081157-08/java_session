public class student {
    String name;

    static void displayCollage() {
        System.out.println("NGP Collage");
    }

    void displayName() {
        System.out.println("Student name: " + name);
    }

    public static void main(String[] args) {
        student.displayCollage();

        student s1 = new student();
        s1.name = "ABC";
        s1.displayName();

        student s2 = new student();
        s2.name = "xyz";
        s2.displayName();
    }
}
