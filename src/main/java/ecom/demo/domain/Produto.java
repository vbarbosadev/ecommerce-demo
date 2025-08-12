package ecom.demo.domain;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;

import java.math.BigDecimal;
import java.util.Map;

@Entity
@Table(name = "produtos")
@Getter // Apenas Getters
@Setter // Setters (necessário pelo JPA/Hibernate)
@NoArgsConstructor // Construtor sem argumentos (necessário pelo JPA/Hibernate)
@AllArgsConstructor // Construtor com todos os argumentos (útil para testes)
public class Produto {
    // ... corpo da classe permanece o mesmo
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(length = 1000)
    private String descricao;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private BigDecimal preco;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> atributos;
}