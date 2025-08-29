package digital.rj.cadastrodepokemons.Pokemons;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RequestMapping
@RestController("/pokemon")
public class PokemonsController {

    private PokemonsService pokemonsService;

    public PokemonsController(PokemonsService pokemonsService){
        this.pokemonsService = pokemonsService;
    }


    @GetMapping("/listar")
    public List<PokemonsModel> listarPokemons(){
        return pokemonsService.listarPokemons();
    }

    @GetMapping("/listar/{id}")
    public PokemonsModel listarPokemonsId(@PathVariable Long id){
        return pokemonsService.listarPokemonsId(id);
    }
}
