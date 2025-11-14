public class Tiguer extends Animal {

    public Tiguer(String name) {
        super(name, "Tiguer", "Grrr");
    }

    @Override
    public PrototypeAnimal clone() {
        return new Tiguer(this.name);
    }

}
