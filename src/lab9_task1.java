public class lab9_task1 {
    public static void main(String[] args) {
        try {
            makeError();
        } catch (NullPointerException e) {
            System.out.println("Oops! Something went wrong. NullPointerException happened.");
            e.printStackTrace();
            System.out.println(e.toString());
        }
    }


    public static void makeError() {
        String text = null;
        int length = text.length();
        System.out.println("Length is: " + length);
    }
}