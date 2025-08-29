package digital.rj.cadastrodepokemons.Treinadores;

import com.fasterxml.jackson.annotation.JsonIgnore;
import digital.rj.cadastrodepokemons.Pokemons.PokemonsModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_treinadores")
public class TreinadoresModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(unique = true)
    private String cpf;

    @Column(name = "cidade")
    private String cidade;

    @Column(name = "idade")
    private int idade;

    @JsonIgnore
    @OneToMany(mappedBy = "treinador")
    private List<PokemonsModel> pokemonModel;

}
