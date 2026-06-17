package com.produtosdaloja.entity;

public abstract class Produto {
    private String nome;
    private int preco;

    public Produto(String nome, int preco){
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome(){
        return this.nome;
    }

    public int getPreco(){
        return this.preco;
    }


    public void exibirInformacoes(){
        System.out.println("Produto: "+ this.nome);
        System.out.println("Preço: "+ this.preco);
    }

}
