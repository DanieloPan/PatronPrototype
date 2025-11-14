public class Monkey extends Animal {

    public Monkey(String name) {
        super(name, "Monkey", "Ooh ooh aah aah");
    }

    @Override
    public PrototypeAnimal clone() {
        return new Monkey(this.name);
    }

}
