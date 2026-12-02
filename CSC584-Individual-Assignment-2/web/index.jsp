<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    pageContext.setAttribute("pageTitle", "Add Profile");
    pageContext.setAttribute("activeNav", "add");
    pageContext.setAttribute("pageWidth", "narrow");
%>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<c:set var="editMode" value="${false}" />
<div class="card">
    <h1 class="center">Personal Profile</h1>
    <p class="subtitle center">Please fill in your details below.</p>
    <%@ include file="/WEB-INF/includes/profileForm.jspf" %>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>
