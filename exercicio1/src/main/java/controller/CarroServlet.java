package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Carro;
import persistence.GenericDao;
import persistence.CarroDao;

@WebServlet("/carro")
public class CarroServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public CarroServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String acao = request.getParameter("acao");
		String placa = request.getParameter("placa");
		
		Carro ca = new Carro();
		String erro = "";
		List<Carro> carros = new ArrayList<>();
		
		try {
			if (acao != null) {
				ca.setPlaca(placa);
				
				GenericDao gDao = new GenericDao();
				CarroDao pDao = new CarroDao(gDao);
				
				if (acao.equalsIgnoreCase("excluir")) {
					pDao.excluir(ca);
					carros = pDao.listar();
					ca = null;
				} else {
					ca = pDao.buscar(ca);
					carros = null;
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			erro = e.getMessage();
		} finally {
			request.setAttribute("erro", erro);
			request.setAttribute("carro", ca);
			request.setAttribute("carros", carros);

			RequestDispatcher dispatcher = 
					request.getRequestDispatcher("carro.jsp");
			dispatcher.forward(request, response);

		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String placa = request.getParameter("placa");
		String marca = request.getParameter("marca");
		String modelo = request.getParameter("modelo");
		String ano = request.getParameter("ano");
		String cor = request.getParameter("cor");
		String cmd = request.getParameter("botao");
		
		Carro ca = new Carro();
		if (!cmd.equalsIgnoreCase("Listar")) {
			ca.setPlaca(placa);
		}
		if (cmd.equalsIgnoreCase("Inserir") || cmd.equalsIgnoreCase("Atualizar")) {
			ca.setMarca(marca);
			ca.setModelo(modelo);
			ca.setAno(Integer.parseInt(ano));
			ca.setCor(cor);
		}
		
		GenericDao gDao = new GenericDao();
		CarroDao pDao = new CarroDao(gDao);
		
		String saida = "";
		String erro = "";
		List<Carro> carros = new ArrayList<Carro>();
		
		try {
			if (cmd.equalsIgnoreCase("Inserir")) {
				pDao.inserir(ca);
				saida = "Carro de placa "+ca.getPlaca()+" inserido com sucesso";
			}
			if (cmd.equalsIgnoreCase("Atualizar")) {
				pDao.atualizar(ca);
				saida = "Carro de placa "+ca.getPlaca()+" modificado com sucesso";
			}
			if (cmd.equalsIgnoreCase("Excluir")) {
				pDao.excluir(ca);
				saida = "Carro de placa "+ca.getPlaca()+" excluido com sucesso";
			}
			if (cmd.equalsIgnoreCase("Buscar")) {
				ca = pDao.buscar(ca);
			}
			if (cmd.equalsIgnoreCase("Listar")) {
				carros = pDao.listar();
			}

		} catch (SQLException | ClassNotFoundException e) {
			erro = e.getMessage();
		} finally {
			if (!cmd.equalsIgnoreCase("Buscar")) {
				ca = null;
			}
			if (!cmd.equalsIgnoreCase("Listar")) {
				carros = null;
			}
			request.setAttribute("erro", erro);
			request.setAttribute("saida", saida);
			request.setAttribute("carro", ca);
			request.setAttribute("carros", carros);

			RequestDispatcher dispatcher = 
					request.getRequestDispatcher("carro.jsp");
			dispatcher.forward(request, response);
		}
		
	}

}