package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import metier.CoursMetier;

import java.io.IOException;
import java.util.List;

import dao.CoursDAO;
import data.Cours;

/**
 * Servlet implementation class ServletAjout
 */
public class ServletAjout extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletAjout() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		
		CoursDAO coursDAO = new CoursDAO(this.getServletContext().getInitParameter("url"), this.getServletContext().getInitParameter("user"), this.getServletContext().getInitParameter("password"));
		
		String initule = request.getParameter("intitule");
		int coef = Integer.parseInt(request.getParameter("coefficient"));
		int duree = Integer.parseInt(request.getParameter("duree"));
		
		Cours c = new Cours();
		c.setIntitule(initule);
		c.setCoef(coef);
		c.setDuree(duree);
		
		boolean insertion = coursDAO.insert(c);
		response.sendRedirect(request.getContextPath()+"/ServletController");
 
	}

}
