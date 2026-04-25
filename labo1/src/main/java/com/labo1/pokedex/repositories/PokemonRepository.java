package com.labo1.pokedex.repositories;

import com.labo1.pokedex.common.PokemonList;
import com.labo1.pokedex.model.Pokemon;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PokemonRepository {

    private final PokemonList pokemonList;

    public List<Pokemon> findAll() {
        return pokemonList.getPokemons();
    }
}
