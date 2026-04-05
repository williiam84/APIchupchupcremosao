package com.apitalita.demo.controller;

import com.apitalita.demo.model.Cupom;
import com.apitalita.demo.model.Produto;
import com.apitalita.demo.service.ProdutoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/admin")
public class ProdutoController {

    private final ProdutoService produtoService;
    private static final String UPLOAD_DIR = "uploads/";

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // ==================== PRODUTOS ====================

    // LISTAR PRODUTOS
    @GetMapping("/produtos")
    public List<Produto> listarProdutos() {
        return produtoService.getProdutoRepository();
    }

    // CADASTRAR PRODUTO COM IMAGEM
    @PostMapping("/produtos")
    public Produto cadastrarProduto(
            @RequestParam String nome,
            @RequestParam String descricao,
            @RequestParam double preco,
            @RequestParam int quantidade,
            @RequestParam("imagem") MultipartFile file
    ) {
        try {
            // cria pasta se não existir
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) dir.mkdirs();

            // nome único da imagem
            String nomeArquivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            // salva imagem
            file.transferTo(new File(UPLOAD_DIR + nomeArquivo));

            // cria produto
            Produto produto = new Produto();
            produto.setNome(nome);
            produto.setDescricao(descricao);
            produto.setPreco(preco);
            produto.setQuantidade(quantidade);
            produto.setImagem(nomeArquivo);

            return produtoService.Cadastrar(produto);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar produto: " + e.getMessage());
        }
    }

    // DELETAR PRODUTO
    @DeleteMapping("/produtos/{id}")
    public boolean removerProduto(@PathVariable Long id) {
        return produtoService.excluirProduto(id);
    }

    // ==================== CUPONS ====================

    // LISTAR CUPONS
    @GetMapping("/cupons")
    public List<Cupom> listarCupons() {
        return produtoService.getCupomRepository();
    }

    // CADASTRAR CUPOM
    @PostMapping("/cupons")
    public Cupom cadastrarCupom(@RequestBody Cupom cupom) {
        return produtoService.CadastrarCupom(cupom);
    }

    // DELETAR CUPOM
    @DeleteMapping("/cupons/{id}")
    public boolean removerCupom(@PathVariable Long id) {
        return produtoService.ExcluirCupom(id);
    }
}