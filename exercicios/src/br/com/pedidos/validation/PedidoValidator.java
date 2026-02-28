package br.com.pedidos.validation;

import br.com.pedidos.exception.ValidacaoException;
import br.com.pedidos.model.Pedido;

public class PedidoValidator implements Validador<Pedido> {

	@Override
	public void validar(Pedido model) {
		pedidoNulo(model);

	}

	private void pedidoNulo(Pedido model) {
		if (model == null) {
			throw new ValidacaoException("Pedido nulo");

		}
		pedidoComProdutoNulo(model);

	}

	private void pedidoComProdutoNulo(Pedido model) {

		if (model.getProduto() == null) {
			throw new ValidacaoException("Pedido com produto não cadastrado");
		}

	}

}
