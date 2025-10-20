package org.example;

import org.example.page.*;

import java.util.ArrayList;
import java.util.List;

public class PetClinic {
    public static void main(String[] args) {
        //Test case
        //create a pet's list
        List<Pet> pets=new ArrayList<>();
        pets.add(new Dog("jako",3,"brr"));
        pets.add(new Dog("jek",1,"brr2"));
        pets.add(new Cat("bar",3,"white"));
        pets.add(new Cat("mi",2,"black"));
        //create vetrinars
        Veterinarian veterinar1=new GeneralVeterinarian("Jhon");
        Veterinarian veterinar2=new SpecialistVeterinarian("mikel","surgery");
//loop to go through the entire list of pets
     for (Pet pet: pets){
         System.out.println(pet.getName() + " is a "+pet.getSpecies()+" and make sound:" + pet.makeSound() + ", he " + pet.getAge() + " years old and he eat:"+pet.eat());
         System.out.println(veterinar1.getName()+", "+veterinar1.examinePet(pet));
         System.out.println(veterinar2.getName()+", "+veterinar2.examinePet(pet));
     }
    }
}