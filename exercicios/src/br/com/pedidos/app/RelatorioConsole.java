package br.com.pedidos.app;

import java.util.List;

import br.com.pedidos.model.Pedido;

public class RelatorioConsole {

    public void mostrarHistorico(List<Pedido> pedidos) {

        for (Pedido p : pedidos) {
            System.out.println(p);
        }
    }
}