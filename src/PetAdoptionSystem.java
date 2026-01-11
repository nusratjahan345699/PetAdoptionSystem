public class PetAdoptionSystem {

    public static void main(String[] args) {

        Dog dog = new Dog("Charlie", 3, "Siberian");
        Cat cat = new Cat("Oliver", 2, "Persian");

        Owner owner = new Owner("Nusrat", "Dhaka");

        owner.adoptPet(dog);
        owner.adoptPet(cat);

        System.out.println();

        dog.makeSound();
        dog.feed();
        dog.play();

        System.out.println();

        cat.makeSound();
        cat.feed();
        cat.play();

        System.out.println();

        System.out.println("Details:");
        System.out.println(owner);
        System.out.println(dog);
        System.out.println(cat);
    }
}
