package cs6310.Pokemon;

import cs6310.Exceptions.BattleLostException;

import java.lang.reflect.InvocationTargetException;

public interface IPokemon {
    void battle(Object pokemon, Integer damage) throws ClassNotFoundException, InvocationTargetException,
            NoSuchMethodException, InstantiationException, IllegalAccessException, BattleLostException;

    void display_info();
}