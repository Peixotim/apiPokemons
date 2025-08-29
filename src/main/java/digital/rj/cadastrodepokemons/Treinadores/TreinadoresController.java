package digital.rj.cadastrodepokemons.Treinadores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/treinadores")
public class TreinadoresController {
    private TreinadoresService treinadoresService;

    public TreinadoresController(TreinadoresService treinadoresService){
        this.treinadoresService = treinadoresService;
    }

    @GetMapping("/listar")
    public List<TreinadoresModel> listarTreinadores(){
        return treinadoresService.listarTodosTreinadores();
    }

    @GetMapping("/listar/{id}")

    public TreinadoresModel listarTreinadoresId(@PathVariable Long id){
        return treinadoresService.listarNinjaPorId(id);
    }
}
