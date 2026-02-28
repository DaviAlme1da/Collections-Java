package br.com.pedidos.validation;

import java.util.Collection;
import java.util.LinkedList;

import br.com.pedidos.exception.ValidacaoException;
import br.com.pedidos.model.Produto;

public class ProdutoValidator implements Validador<Produto> {

	private Collection<Produto> produtosValidados;

	public ProdutoValidator() {
		this.produtosValidados = new LinkedList<Produto>();
	}

	@Override
	public void validar(Produto model) {
		nomeNulo(model);
		produtosValidados.add(model);
	}

	private void nomeNulo(Produto model) {
		if (model.getNome() == null) {
			throw new ValidacaoException("O nome do produto não pode ser nulo");
		}
		precoNulo(model);
	}

	private void precoNulo(Produto model) {

		if (Float.isNaN(model.getPreco())) {
			throw new ValidacaoException("O preco do produto não pode ser nulo");
		}
		precoNegativo(model);
	}

	private void precoNegativo(Produto model) {

		if (model.getPreco() <= 0) {
			throw new ValidacaoException("preço do produto deve ser maior que zero");
		}

		nomeCurto(model);
	}

	private void nomeCurto(Produto model) {

		if (model.getNome().length() <= 2) {
			throw new ValidacaoException("nome do produto inválido(curto)");
		}

		produtoJaCadastrado(model);
	}

	private void produtoJaCadastrado(Produto model) {

		for (Produto produtos : produtosValidados) {
			
			boolean mesmoNome = produtos.getNome().equalsIgnoreCase(model.getNome());
			boolean mesmoPreco = produtos.getPreco() == model.getPreco();

			if (mesmoNome && mesmoPreco) {
				throw new ValidacaoException("Produto ja cadastrado");
			}
		}

	}

}
