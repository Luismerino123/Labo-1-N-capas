package com.labo1.pokedex.common;

import com.labo1.pokedex.model.Pokemon;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PokemonList {

    private final List<Pokemon> pokemons;

    public PokemonList() {
        this.pokemons = new ArrayList<>();

        this.pokemons.add(Pokemon.builder()
                .nombre("Charmander")
                .tipo("Fuego")
                .debilidades(List.of("Agua", "Roca", "Tierra"))
                .zonas(List.of("Cueva", "Montaña"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Charmeleon")
                .tipo("Fuego")
                .debilidades(List.of("Agua", "Roca", "Tierra"))
                .zonas(List.of("Cueva", "Montaña", "Volcán"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Squirtle")
                .tipo("Agua")
                .debilidades(List.of("Planta", "Eléctrico"))
                .zonas(List.of("Mar", "Lago"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Psyduck")
                .tipo("Agua")
                .debilidades(List.of("Planta", "Eléctrico"))
                .zonas(List.of("Lago", "Río"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Bulbasaur")
                .tipo("Planta")
                .debilidades(List.of("Fuego", "Hielo", "Volador", "Veneno"))
                .zonas(List.of("Bosque", "Hierba Alta"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Pikachu")
                .tipo("Eléctrico")
                .debilidades(List.of("Tierra"))
                .zonas(List.of("Bosque", "Hierba Alta"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Raichu")
                .tipo("Eléctrico")
                .debilidades(List.of("Tierra"))
                .zonas(List.of("Hierba Alta", "Ciudad"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Geodude")
                .tipo("Roca")
                .debilidades(List.of("Agua", "Planta", "Lucha", "Tierra", "Acero"))
                .zonas(List.of("Cueva", "Montaña"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Gastly")
                .tipo("Fantasma")
                .debilidades(List.of("Fantasma", "Siniestro"))
                .zonas(List.of("Torre Pokémon", "Edificio Abandonado"))
                .region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .nombre("Eevee")
                .tipo("Normal")
                .debilidades(List.of("Lucha"))
                .zonas(List.of("Hierba Alta", "Ciudad"))
                .region("Kanto")
                .build());
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }
}
