<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (request.getAttribute("profile") == null) { 
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
        return;
    }
    pageContext.setAttribute("pageTitle", "Edit Profile");
    pageContext.setAttribute("activeNav", "list");
    pageContext.setAttribute("pageWidth", "narrow");
%>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<c:set var="editMode" value="${true}" />
<div class="card">
    <h1 class="center">Edit Profile</h1>
    <p class="subtitle center">Update the details below and save your changes.</p>
    <%@ include file="/WEB-INF/includes/profileForm.jspf" %>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>
