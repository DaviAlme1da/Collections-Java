package br.com.pedidos.validation;

import java.util.Collection;
import java.util.Map;

import br.com.pedidos.exception.ValidacaoException;

public class ColecaoVaziaValidator implements Validador<Object> {

	@Override
	public void validar(Object model) {
		
		consoleNuloMap(model);
	}

	private void consoleNuloMap(Object model) {
		if(model instanceof Map && ((Map<?, ?>) model).isEmpty()) {
			throw new ValidacaoException("não informações para imprimir");
		}
		
		consoleNuloQueue(model);
	}

	private void consoleNuloQueue(Object model) {
		if(model instanceof Collection && ((Collection<?>) model).isEmpty()) {
			throw new ValidacaoException("não informações para imprimir");
		}
		
	}
	
}
