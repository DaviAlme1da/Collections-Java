package br.com.pedidos.app;

import java.util.Scanner;

import br.com.pedidos.exception.ValidacaoException;
import br.com.pedidos.model.Pedido;
import br.com.pedidos.model.Prioridade;
import br.com.pedidos.model.Produto;
import br.com.pedidos.service.PedidoService;
import br.com.pedidos.service.ProdutoService;
import br.com.pedidos.service.RelatorioService;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		ProdutoService produtoService = new ProdutoService();
		PedidoService pedidoService = new PedidoService();
		RelatorioService relatorioService = new RelatorioService();
		RelatorioConsole relatorioConsole = new RelatorioConsole();
		ProdutoConsole produtoConsole = new ProdutoConsole();

		int opcao;

		do {

			System.out.println("\n=== SISTEMA DE PEDIDOS ===");
			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Listar produtos");
			System.out.println("3 - Criar pedido");
			System.out.println("4 - Ver próximo pedido");
			System.out.println("5 - Atender pedido");
			System.out.println("6 - Mostrar histórico");
			System.out.println("0 - Sair");

			opcao = sc.nextInt();

			switch (opcao) {

			case 1:
				System.out.print("Nome do produto: ");
				String nome = sc.next();

				System.out.print("Preço: ");
				float preco = sc.nextFloat();

				try {

					produtoService.criarProduto(nome, preco);

					System.out.println("Produto criado!");
				} catch (ValidacaoException e) {

					System.out.println("Erro:  " + e.getMessage());

				}
				break;

			case 2:
				try {
					produtoConsole.listarProdutos(produtoService.listarProdutos());

				} catch (ValidacaoException e) {

					System.out.println("Erro: " + e.getMessage());

				}
				break;

			case 3:

				System.out.print("Id do produto: ");
				int idProduto = sc.nextInt();

				Produto produto = produtoService.buscarProdutoId(idProduto);

				System.out.print("Prioridade (1-ALTA | 2-NORMAL): ");
				int prioridadeEscolhida = sc.nextInt();

				Prioridade prioridade = (prioridadeEscolhida == 1) ? Prioridade.ALTA : Prioridade.NORMAL;

				try {

					pedidoService.criarPedido(produto, prioridade);

					System.out.println("Pedido criado com sucesso.");

				} catch (ValidacaoException e) {

					System.out.println("Erro: " + e.getMessage());

				}

				break;

			case 4:
				try {

					System.out.println("Proximo pedido: " + pedidoService.fornecerProximoPedido());
				} catch (ValidacaoException e) {
					System.out.println("Fila vazia: " + e.getMessage());
				}

				break;
			case 5:

				try {
					Pedido atender = pedidoService.atenderProximoPedido();

					System.out.println("Pedido atendido: " + atender);

					relatorioService.adicionar(atender);
				} catch (ValidacaoException e) {

					System.out.println("Fila vazia: " + e.getMessage());

				}
				break;

			case 6:

				try {

					relatorioConsole.mostrarHistorico(relatorioService.getHistorico());

				} catch (ValidacaoException e) {
					System.out.println("Erro: " + e.getMessage());
				}
				break;

			case 0:
				System.out.println("Encerrando...");
				break;

			default:
				System.out.println("Opção inválida.");
			}

		} while (opcao != 0);

		sc.close();
	}

}
