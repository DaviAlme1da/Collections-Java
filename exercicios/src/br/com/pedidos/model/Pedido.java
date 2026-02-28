package br.com.pedidos.model;

public class Pedido implements Comparable<Pedido> {
	private int numero;
	private Produto produto;
	private Prioridade prioridade;
	private int ordemChegada;

	public Pedido(int numero, Produto produto, Prioridade prioridade, int ordemChegada) {
		this.numero = numero;
		this.produto = produto;
		this.prioridade = prioridade;
		this.ordemChegada = ordemChegada;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Prioridade getPrioridade() {
		return prioridade;
	}

	public void setPrioridade(Prioridade prioridade) {
		this.prioridade = prioridade;
	}

	@Override
	public int compareTo(Pedido o) {

		if (this.prioridade.getPrioridade() == o.prioridade.getPrioridade()) {
			return Integer.compare(this.ordemChegada, o.ordemChegada);
		}

		return Integer.compare(this.prioridade.getPrioridade(), o.prioridade.getPrioridade());
	}

	@Override
	public String toString() {
		return "Pedido [numero=" + numero + ", produto=" + produto + ", prioridade=" + prioridade + ", ordemChegada="
				+ ordemChegada + "]";
	}

	
	
}