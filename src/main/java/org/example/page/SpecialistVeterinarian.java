package org.example.page;

public class SpecialistVeterinarian implements Veterinarian{
    private String name;
    private String specialty;

    public SpecialistVeterinarian(String name,String specialty) {
        this.name=name;
        this.specialty = specialty;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String examinePet(Pet pet) {
        return "specialist veterinarian in "+ specialty+" say that the "+pet.getName()+" is good and is now he "+pet.getAge()+" years old";
    }
}
