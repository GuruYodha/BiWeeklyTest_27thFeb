package com.insurance.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insurance.dao.CustomerDao;
import com.insurance.dao.PolicyDao;
import com.insurance.entity.Customer;
import com.insurance.entity.Policy;

/**
 * Servlet implementation class AddPolicyServlet
 */
@WebServlet("/AddPolicyServlet")
public class AddPolicyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddPolicyServlet() {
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
		
		String name = request.getParameter("name");
        int amount = Integer.parseInt(request.getParameter("amount"));
        int time = Integer.parseInt(request.getParameter("time"));

        Policy p=new Policy();
        p.setAmount(amount);
        p.setDuration(time);
        p.setName(name);

        PolicyDao pd= new PolicyDao();
        pd.addPolicy(p);

        response.sendRedirect("policySuccessfullyAdded.jsp");
	}

}
