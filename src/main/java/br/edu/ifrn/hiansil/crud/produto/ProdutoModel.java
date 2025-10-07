package br.edu.ifrn.hiansil.crud.produto;

import lombok.Data;

@Data
public class ProdutoModel {
    private Long id;
    private String nome;
    private double preco;
    private int quantidade;
}
