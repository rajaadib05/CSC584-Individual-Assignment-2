<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    pageContext.setAttribute("pageTitle", "Something went wrong");
    pageContext.setAttribute("activeNav", "");
    pageContext.setAttribute("pageWidth", "narrow");
%>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="card">
    <h1>Database problem</h1>
    <p class="subtitle">The page could not reach the database.</p>
    <div class="alert alert-error" role="alert"><c:out value="${errorMessage}" /></div>
    <p class="hint" style="margin-bottom:16px">
        Check that the Java DB server is started (Services &gt; Databases &gt; Java DB &gt; Start Server), that
        <strong>database.sql</strong> has been run on <strong>StudentProfilesDB</strong>, and that the database name, user
        and password in <strong>DBConnection.java</strong> are correct.
    </p>
    <a href="${ctx}/ProfileServlet" class="btn">Try again</a>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>
