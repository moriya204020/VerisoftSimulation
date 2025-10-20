package org.example.page;

public class GeneralVeterinarian implements Veterinarian{
    private String name;

    public GeneralVeterinarian(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String examinePet(Pet pet) {
        return "general veterinarian say that the "+pet.getName()+" is good";
    }
}
