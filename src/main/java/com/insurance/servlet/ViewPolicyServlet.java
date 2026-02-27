package com.insurance.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insurance.dao.PolicyDao;
import com.insurance.entity.Policy;

@WebServlet("/viewPolicies")
public class ViewPolicyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PolicyDao dao = new PolicyDao();
        List<Policy> policies = dao.viewPolicies();

        request.setAttribute("policyList", policies);

        RequestDispatcher rd = request.getRequestDispatcher("viewPolicies.jsp");
        rd.forward(request, response);
    }
}