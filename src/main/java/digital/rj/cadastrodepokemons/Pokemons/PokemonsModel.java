package digital.rj.cadastrodepokemons.Pokemons;

import digital.rj.cadastrodepokemons.Treinadores.TreinadoresModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_pokemons")
public class PokemonsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "tipoElemental")
    private String tipoElemental;

    @Column(name = "altura")
    private double altura;

    @ManyToOne
    @JoinColumn(name = "treinador_id")
    private TreinadoresModel treinador; //O nome tem que ser o mesmo que está sendo chamado no Mapped
}
