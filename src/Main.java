public class Main {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Мурзик");
        Cat cat2 = new Cat("Барсик");
        Dog dog1 = new Dog("Бобик");
        Dog dog2 = new Dog("Шарик");

        cat1.run(150);
        cat1.swim(5);

        cat2.run(250);
        dog1.run(400);
        dog1.swim(8);
        dog2.run(600);
        dog2.swim(15);

        System.out.println("\nВсего животных: " + Animal.getAnimalCount());
        System.out.println("Котов: " + Cat.getCatCount());
        System.out.println("Собак: " + Dog.getDogCount());
    }
}
