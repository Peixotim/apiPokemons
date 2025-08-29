package digital.rj.cadastrodepokemons.Pokemons;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonsService {
    private PokemonsRepository pokemonsRepository;

    public PokemonsService(PokemonsRepository pokemonsRepository){
        this.pokemonsRepository = pokemonsRepository;
    }


    public List<PokemonsModel> listarPokemons(){
        return pokemonsRepository.findAll();
    }

    public PokemonsModel listarPokemonsId(Long id){
        Optional<PokemonsModel> modelPokemon = pokemonsRepository.findById(id);
        return modelPokemon.orElseThrow(RuntimeException::new);

    }
}

