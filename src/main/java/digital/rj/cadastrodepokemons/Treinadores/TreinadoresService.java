package digital.rj.cadastrodepokemons.Treinadores;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class TreinadoresService {

    TreinadoresRepository treinadoresRepository;

    public TreinadoresService(TreinadoresRepository treinadoresRepository){
         this.treinadoresRepository = treinadoresRepository;
    }


//    public TreinadoresModel listarPorCpf(String cpf){
//        Optional<TreinadoresModel> treinadoresModel = treinadoresRepository.findById(cpf);
//
//    }



    public TreinadoresModel listarNinjaPorId(Long id){
        Optional<TreinadoresModel> model = treinadoresRepository.findById(id);
                return model.orElseThrow(RuntimeException::new);
    }

    public List<TreinadoresModel> listarTodosTreinadores(){
        return treinadoresRepository.findAll();
    }




}
