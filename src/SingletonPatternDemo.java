public class SingletonPatternDemo {
    public static void main(String[] args) {
        SingleObject first = SingleObject.getInstance();
        SingleObject second = SingleObject.getInstance();

        first.showMessage();
        second.showMessage();

        System.out.println("Samma instans: " + (first == second));
    }
}
