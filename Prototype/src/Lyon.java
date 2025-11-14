public class Lyon extends Animal {

    public Lyon(String name) {
        super(name, "Lyon", "Roar");
    }

    @Override
    public PrototypeAnimal clone() {
        return new Lyon(this.name);
    }

}
