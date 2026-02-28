package br.com.pedidos.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import br.com.pedidos.model.Pedido;
import br.com.pedidos.validation.ColecaoVaziaValidator;

public class RelatorioService {

    private Queue<Pedido> pedidosLancados = new LinkedList<>();
    private ColecaoVaziaValidator  validarColecaoVazia;
    
    public RelatorioService() {
    	this.validarColecaoVazia = new ColecaoVaziaValidator();
    }

    public void adicionar(Pedido pedido) {
        pedidosLancados.offer(pedido);
    }

    public List<Pedido> getHistorico() {
    	validarColecaoVazia.validar(pedidosLancados);
        return List.copyOf(pedidosLancados);
    }
}
