package src.factories;


import src.burgers.Burger;
import src.garlicbreads.GarlicBread;

// Abstract Factory
public interface Factory {
    Burger createBurger(String type);      // type: basic, wheat, standard, premium
    GarlicBread createGarlicBread(String type);
}
