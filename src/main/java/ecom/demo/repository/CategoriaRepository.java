package ecom.demo.repository;

import ecom.demo.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByNomeIgnoreCase(String nome);

}



/*
*
* // Dentro de ProdutoRepository.java
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // ... outros métodos ...

    @Query("SELECT p FROM Produto p WHERE p.preco BETWEEN :min AND :max ORDER BY p.preco ASC")
    List<Produto> buscarProdutosPorFaixaDePreco(
        @Param("min") BigDecimal precoMinimo,
        @Param("max") BigDecimal precoMaximo
    );
}
*
* */
 /*
 * Alternativa com @Query para buscar categorias contendo um termo.
 * JPQL: SELECT c FROM Categoria c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :termoBusca, '%'))
 *//*
@Query("SELECT c FROM Categoria c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :termoBusca, '%'))")
List<Categoria> buscarPorNomeContendo(@Param("termoBusca") String termoBusca);

*
* */