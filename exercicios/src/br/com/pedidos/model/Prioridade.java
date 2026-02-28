package br.com.pedidos.model;

public enum Prioridade {
	ALTA(1), NORMAL(2);

	private final int prioridade;

	Prioridade(int prioridade) {
		this.prioridade = prioridade;
	}

	public int getPrioridade() {
		return prioridade;
	}
}