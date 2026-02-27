<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.insurance.entity.Policy" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert Title Here</title>
</head>
<body>

<h1>The Available Policies Are</h1>

<table border="2px">
    <tr>
        <th>Policy ID</th>
        <th>Name</th>
        <th>Amount</th>
        <th>Duration</th>
    </tr>

    <% 
        
        List<Policy> policyList = (List<Policy>)request.getAttribute("policyList");
        if (policyList != null) {
            for (Policy policy : policyList) {
    %>
        <tr>
            <td><%= policy.getPolicyId() %></td>
            <td><%= policy.getName() %></td>
            <td><%= policy.getAmount() %></td>
            <td><%= policy.getDuration() %></td>
        </tr>
    <% 
            }
        } else { 
    %>
        <tr>
            <td>No policies available.</td>
        </tr>
    <% } 
    
    %>
</table><br>
<h1>Do you want to purchase Policies?</h1>
<button>
    <a href="purchasePolicy.jsp">Yes</a>
</button>
<br/>
<button>
    <a href="index.jsp">No</a>
</button>
<br/>
</body>
</html>