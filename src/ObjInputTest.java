public class ObjInputTest {
    public static void main(String[] args) {
        SafeInputObject input = new SafeInputObject();

        String name = input.getNonZeroLenString("Enter your name");
        System.out.println("You entered: " + name);

        int age = input.getRangedInt("Enter your age", 1, 120);
        System.out.println("You entered age: " + age);

        int lucky = input.getInt("Enter any number");
        System.out.println("You entered: " + lucky);

        double price = input.getRangedDouble("Enter a price", 0, 1000);
        System.out.println("Price: " + price);

        double weight = input.getDouble("Enter a weight");
        System.out.println("Weight: " + weight);

        boolean confirm = input.getYNConfirm("Are you sure?");
        System.out.println("Confirmed? " + confirm);

        String code = input.getRegExString("Enter a code (3 letters + 3 digits)", "[A-Z]{3}\\d{3}");
        System.out.println("Code entered: " + code);
    }
}
