package br.com.pedidos.service;

import java.util.PriorityQueue;
import java.util.Queue;

import br.com.pedidos.model.Pedido;
import br.com.pedidos.model.Prioridade;
import br.com.pedidos.model.Produto;
import br.com.pedidos.validation.PedidoValidator;

public class PedidoService {

	private Queue<Pedido> fila;
	private int ordemChegada;
	private int proximoNumero;
	private PedidoValidator validarPedido;

	public PedidoService() {
		fila = new PriorityQueue<>();
		this.ordemChegada = 1;
		this.proximoNumero = 1;
		this.validarPedido = new PedidoValidator();
	}

	public void criarPedido(Produto produto, Prioridade prioridade) {

		Pedido pedido = new Pedido(proximoNumero, produto, prioridade, ordemChegada);

		validarPedido.validar(pedido);
		
		fila.offer(pedido);
		proximoNumero++;
		ordemChegada++;
	}

	public Pedido atenderProximoPedido() {
		validarPedido.validar(this.fornecerProximoPedido());
		return fila.poll();
	}

	public boolean possuiPedidos() {
		return !fila.isEmpty();
	}

	public Pedido fornecerProximoPedido() {
		validarPedido.validar(fila.peek());
		
		return fila.peek();
	}

}
