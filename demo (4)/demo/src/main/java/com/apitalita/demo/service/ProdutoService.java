package com.apitalita.demo.service;

import com.apitalita.demo.ProdutoRepository;
import com.apitalita.demo.model.Cupom;
import com.apitalita.demo.model.Produto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final CupomRepository cupomRepository;

    public ProdutoService(ProdutoRepository produtoRepository,  CupomRepository cupomRepository) {
        this.produtoRepository = produtoRepository;
        this.cupomRepository = cupomRepository;
    }



    //BUSCAR POR ID
    public Produto BuscarPorId(long id){
        Optional<Produto> produto = produtoRepository.findById(id);
        return  produto.orElse(null);
    }

    //CADASTRAR PRODUTO
    public Produto Cadastrar(Produto produto){
        return produtoRepository.save(produto);
    }

    //EXCLUIR PRODUTO
    public boolean excluirProduto(long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    //CADASTRAR CUPOM
    public Cupom CadastrarCupom(Cupom cupom){
        return cupomRepository.save(cupom);
    }

    //EXCLUIR CUPOM
    public boolean ExcluirCupom(long id){
        if (!cupomRepository.existsById(id)) {
            cupomRepository.deleteById(id);
            return true;
        }
        return false;
    }
    //LISTAR PRODUTOS
    public List<Produto> getProdutoRepository() {
        return produtoRepository.findAll();
    }
    //LISTAR CUPONS
    public List<Cupom> getCupomRepository() {
        return cupomRepository.findAll();
    }
}
