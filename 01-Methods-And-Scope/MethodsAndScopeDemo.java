public class MethodsAndScopeDemo {

    static String moduleName = "Module 02 - Java Basics";

    public static int calculateMarks(int theory, int practical) {
        return theory + practical;
    }

    public static double calculateMarks(double theory, double practical, double bonus) {
        return theory + practical + bonus;
    }

    public static void tryModifyPrimitive(int score) {
        score = score + 10;
        System.out.println("Inside method score: " + score);
    }

    public static void main(String[] args) {
        int studentScore = 75;

        System.out.println("Course: " + moduleName);
        System.out.println("Overloaded int sum: " + calculateMarks(40, 35));
        System.out.println("Overloaded double sum: " + calculateMarks(40.5, 35.0, 4.5));

        tryModifyPrimitive(studentScore);
        System.out.println("Outside method score (unchanged): " + studentScore);
    }
}
