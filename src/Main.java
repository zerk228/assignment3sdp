public class Main {
    public static void main(String[] args) {

        Cat siamese = new SiameseCat();
        Cat persian = new PersianCat();

        Cat robotCat = new RobotCatAdapter(new RobotCat());

        System.out.println("==============");
        siamese.meow();
        persian.meow();
        robotCat.meow();
    }
}