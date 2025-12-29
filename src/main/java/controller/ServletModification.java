package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import dao.CoursDAO;
import data.Cours;

/**
 * Servlet implementation class ServletModification
 */
public class ServletModification extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ServletModification() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);

		CoursDAO coursDAO = new CoursDAO(this.getServletContext().getInitParameter("url"),
				this.getServletContext().getInitParameter("user"),
				this.getServletContext().getInitParameter("password"));
		
		int id = (int) session.getAttribute("id");
		String initule = request.getParameter("intitule");
		int coef = Integer.parseInt(request.getParameter("coefficient"));
		int duree = Integer.parseInt(request.getParameter("duree"));
		
		Cours c = new Cours();
		c.setIdCours(id);
		c.setIntitule(initule);
		c.setCoef(coef);
		c.setDuree(duree);
		
		boolean modification = coursDAO.update(c);
		response.sendRedirect(request.getContextPath()+"/ServletController");
	}

}
