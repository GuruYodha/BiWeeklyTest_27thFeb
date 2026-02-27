package com.insurance.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insurance.dao.PolicyDao;
import com.insurance.entity.Policy;

/**
 * Servlet implementation class PurchasePolicyServlet
 */
@WebServlet("/PurchasePolicyServlet")
public class PurchasePolicyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PurchasePolicyServlet() {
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
		
		int policyNo=Integer.parseInt(request.getParameter("policyno"));
		
		PolicyDao pd=new PolicyDao();
		Policy p= pd.purchasePolicy(policyNo);
		
		if(p!=null) {
		response.sendRedirect("policySuccessfullyPurchased.jsp");
		}
		else {
			response.sendRedirect("policyPurchasingUnsuccessful.jsp");
		}
	}

}
