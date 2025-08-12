package ecom.demo.service;

import ecom.demo.domain.Categoria;
import ecom.demo.domain.Produto;
import ecom.demo.dto.ProdutoDTO;
import ecom.demo.repository.CategoriaRepository;
import ecom.demo.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional
    public ProdutoDTO criarProduto(ProdutoDTO produtoDTO) {
        Categoria categoria = categoriaRepository.findById(produtoDTO.categoriaId())
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada com ID: " + produtoDTO.categoriaId()));

        Produto produto = new Produto();
        produto.setNome(produtoDTO.nome());
        produto.setDescricao(produtoDTO.descricao());
        produto.setPreco(produtoDTO.preco());
        produto.setSku(produtoDTO.sku());
        produto.setAtributos(produtoDTO.atributos());
        produto.setCategoria(categoria);

        Produto produtoSalvo = produtoRepository.save(produto);
        return paraDTO(produtoSalvo);
    }

    @Transactional(readOnly = true)
    public ProdutoDTO buscarPorId(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com ID: " + id));
        return paraDTO(produto);
    }

    //Metodo utilitário para converter Entidade para DTO (agora usando o construtor do record)
    private ProdutoDTO paraDTO(Produto produto) {
        // A conversão agora é uma chamada de construtor única, limpa e segura.
        return new ProdutoDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getSku(),
                produto.getPreco(),
                produto.getCategoria() != null ? produto.getCategoria().getId() : null,
                produto.getCategoria() != null ? produto.getCategoria().getNome() : null,
                produto.getAtributos()
        );
    }
}