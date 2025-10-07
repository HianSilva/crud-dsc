package br.edu.ifrn.hiansil.crud.produto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private ArrayList<ProdutoModel> produtos = new ArrayList<>();

    @GetMapping
    public ResponseEntity listar() {
        return ResponseEntity.ok().body(produtos);
    }

    @PostMapping
    public ResponseEntity criar(@RequestBody ProdutoModel produto) {
        produtos.add(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @GetMapping("/{id}")
    public ResponseEntity buscar(@PathVariable Long id) {
        for (ProdutoModel produto : produtos) {
            if (produto.getId().equals(id)) {
                return ResponseEntity.ok().body(produto);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id) {
        for (ProdutoModel produto : produtos) {
            if (produto.getId().equals(id)) {
                produtos.remove(produto);
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity atualizar(@PathVariable Long id, @RequestBody ProdutoModel produtoAtualizado) {
        for (ProdutoModel produto : produtos) {
            if (produto.getId().equals(id)) {
                produto.setNome(produtoAtualizado.getNome());
                produto.setPreco(produtoAtualizado.getPreco());
                produto.setQuantidade(produtoAtualizado.getQuantidade());
                return ResponseEntity.status(HttpStatus.OK).body(produto);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/search")
    public ResponseEntity buscarPorNome(@RequestParam String nome) {
        ArrayList<ProdutoModel> resultados = new ArrayList<>();

        for (ProdutoModel produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                resultados.add(produto);
            }
        }
        if (resultados.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(resultados);
    }
}
