package ecom.demo.service;

import ecom.demo.domain.Categoria;
import ecom.demo.domain.Produto;
import ecom.demo.dto.CategoriaDTO;
import ecom.demo.dto.ProdutoDTO;
import ecom.demo.repository.CategoriaRepository;
import ecom.demo.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    private static List<Categoria> categoriasCACHE = new ArrayList<>();

    public CategoriaService() {
        categoriasCACHE = categoriaRepository.findAll();
    }


    @Transactional
    // realiza a criação da categoria e adiciona a lista de categorias no cache
    public CategoriaDTO criarCategoria(CategoriaDTO categoriaDTO) {
        if (categoriaDTO.nome() == null || categoriaDTO.nome().trim().isEmpty()){
            throw new EntityNotFoundException("Categoria enviada sem nome!");
        } else if(categoriasCACHE.contains(categoriaDTO.nome())){
            throw new IllegalArgumentException("Nome de categoria já existente!");
        }

        Categoria categoria = new Categoria();
        categoria.setNome(categoriaDTO.nome());
        categoria = categoriaRepository.save(categoria);
        categoriasCACHE.add(categoria);
        return new CategoriaDTO(categoria.getId(), categoria.getNome());
    }

    @Transactional(readOnly = true)
    public CategoriaDTO buscarPorCategoria(String categoriaNome){
        Optional<Categoria> cat = categoriaRepository.findByNomeIgnoreCase(categoriaNome);
        if(cat.isPresent()){
            return new CategoriaDTO(cat.get().getId(), cat.get().getNome());
        } else {
            throw new EntityNotFoundException("Categoria" + categoriaNome + " não encontrada!");
        }

    }

}