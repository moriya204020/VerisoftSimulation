package org.example.page;

public class Dog extends Pet {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age, "Dog");
        this.breed=breed;
    }

    @Override
    public String makeSound() {
        return "bark";
    }

    @Override
    public String eat() {
        return "dog food";
    }
}
