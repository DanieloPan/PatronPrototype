public class Main {
    public static void main(String[] args) throws Exception {
        Lyon lyon = new Lyon("Muphasa" );
        Tiguer tiguer = new Tiguer("Richard Parker");
        Monkey  monkey = new Monkey("George");

        Lyon clonedLyon = (Lyon) lyon.clone();
        Tiguer clonedTiguer = (Tiguer) tiguer.clone();
        Monkey clonedMonkey = (Monkey) monkey.clone();

        System.out.println(clonedLyon);
        System.out.println(clonedTiguer);
        System.out.println(clonedMonkey);
    }
}
