package br.com.pedidos.app;

import java.util.Map;

import br.com.pedidos.model.Produto;

public class ProdutoConsole {

	public void listarProdutos(Map<Integer, Produto> produtos) {
		produtos.forEach((id, prodtuo) -> {
			System.out.println("id = " + id + " " + prodtuo);
		});
	}
}
