package br.com.pedidos.service;

import java.util.HashMap;
import java.util.Map;

import br.com.pedidos.model.Produto;
import br.com.pedidos.validation.ColecaoVaziaValidator;
import br.com.pedidos.validation.ProdutoValidator;

public class ProdutoService {
	private Map<Integer, Produto> produtos;
	private int proximoId;
	private ProdutoValidator validadorProduto;
	private ColecaoVaziaValidator validarColecaoVazia;

	public ProdutoService() {
		this.produtos = new HashMap<Integer, Produto>();
		this.validadorProduto = new ProdutoValidator();
		this.validarColecaoVazia = new ColecaoVaziaValidator();
		this.proximoId = 1;
	}

	public void criarProduto(String nomeProduto, float precoProduto) {
		Produto produto = new Produto(proximoId, nomeProduto, precoProduto);
		validadorProduto.validar(produto);

		produtos.put(proximoId, produto);
		proximoId++;
	}

	public Produto buscarProdutoId(int idProduto) {
		return produtos.get(idProduto);
	}

	public Map<Integer, Produto> listarProdutos() {

		validarColecaoVazia.validar(Map.copyOf(produtos));
		return Map.copyOf(produtos);

	}
}