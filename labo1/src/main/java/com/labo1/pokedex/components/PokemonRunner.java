package com.labo1.pokedex.components;

import com.labo1.pokedex.model.Pokemon;
import com.labo1.pokedex.services.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Order(1)
public class PokemonRunner implements CommandLineRunner {

    private final PokemonService pokemonService;

    @Override
    public void run(String... args) {
        System.out.println("\n========== POKEDEX DEL PROFESOR OAK ==========");

        System.out.println("\n--- Pokémon de tipo Fuego ---");
        printPokemons(pokemonService.filtrarPorTipo("Fuego"));

        System.out.println("\n--- Pokémon encontrados en Bosque ---");
        printPokemons(pokemonService.filtrarPorZona("Bosque"));

        System.out.println("\n--- Pokémon con debilidad Tierra ---");
        printPokemons(pokemonService.filtrarPorDebilidad("Tierra"));

        System.out.println("\n===============================================\n");
    }

    private void printPokemons(List<Pokemon> pokemons) {
        pokemons.forEach(p ->
                System.out.printf("[PKMN] Nombre: %s | Tipo: %s | Debilidades: %s%n",
                        p.getNombre(),
                        p.getTipo(),
                        String.join(", ", p.getDebilidades()))
        );
    }
}
