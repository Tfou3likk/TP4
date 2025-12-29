package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import dao.CoursDAO;
import data.Cours;

/**
 * Servlet implementation class ServletController
 */
public class ServletController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CoursDAO coursdao;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletController() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    public void init(){
    	
    	coursdao = new CoursDAO(this.getServletContext().getInitParameter("url"), this.getServletContext().getInitParameter("user"), this.getServletContext().getInitParameter("password"));
		
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession();
		
		List<Cours> cours = coursdao.findAll();
		
		
		
		String parametre = request.getParameter("parametre");
		session.setAttribute("parametre", parametre);
		
		if( request.getParameter("parametre") !=null && (request.getParameter("parametre").equals("Ajout") || request.getParameter("parametre").equals("Modification"))) {
			if(parametre.equals("Modification")) {
				int id = Integer.parseInt(request.getParameter("id"));
				Cours coursEnCours = coursdao.findById(id);
				session.setAttribute("id", id);
				session.setAttribute("coursEnCours", coursEnCours);
			}
			
			response.sendRedirect(request.getContextPath()+"/FormulaireCours.jsp");
			//request.getRequestDispatcher("/FormulaireCours.jsp").forward(request, response);
			return;
		}
		
		session.setAttribute("cours", cours);
		response.sendRedirect(request.getContextPath()+"/ListeCours.jsp");
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
