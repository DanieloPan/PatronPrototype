public abstract class Animal implements PrototypeAnimal {
    protected String name;
    protected String specie;
    protected String sound;

    public Animal(String name, String specie, String sound) {
        this.name = name;
        this.specie = specie;
        this.sound = sound;
    }
    
    @Override
    public String toString() {
        return name + " the " + specie + " says " + sound;
    } 

    @Override
    public abstract PrototypeAnimal clone();

}
