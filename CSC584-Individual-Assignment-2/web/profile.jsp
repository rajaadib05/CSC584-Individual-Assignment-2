<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (request.getAttribute("profile") == null) {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
        return;
    }
    pageContext.setAttribute("pageTitle", "Profile");
    pageContext.setAttribute("activeNav", "list");
    pageContext.setAttribute("pageWidth", "narrow");
%>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="card">
    <div class="profile-header">
        <div class="avatar"><c:out value="${fn:toUpperCase(fn:substring(profile.name, 0, 1))}" /></div>
        <h1><c:out value="${profile.name}" /></h1>
        <p class="badge"><c:out value="${profile.studentID}" /></p>
    </div>

    <div class="detail-row">
        <span class="label">Programme</span>
        <span class="value"><c:out value="${profile.programme}" /></span>
    </div>
    <div class="detail-row">
        <span class="label">Email</span>
        <span class="value"><c:out value="${profile.email}" /></span>
    </div>
    <div class="detail-row">
        <span class="label">Hobbies</span>
        <span class="value">
            <c:forEach var="h" items="${fn:split(profile.hobbies, ',')}">
                <c:if test="${not empty fn:trim(h)}"><span class="chip"><c:out value="${fn:trim(h)}" /></span></c:if>
            </c:forEach>
        </span>
    </div>
    <div class="detail-row intro-box">
        <span class="label">Self-Introduction</span>
        <p class="value"><c:out value="${profile.introduction}" /></p>
    </div>

    <div class="button-row">
        <a class="btn" href="${ctx}/ProfileServlet?action=edit&amp;id=<c:out value='${profile.studentID}'/>">Edit</a>
        <form action="${ctx}/ProfileServlet" method="post"
              data-confirm="Delete the profile for ${fn:escapeXml(profile.name)}? This cannot be undone.">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="studentID" value="<c:out value='${profile.studentID}'/>">
            <button type="submit" class="btn btn-danger">Delete</button>
        </form>
    </div>
    <div class="button-row">
        <a class="btn btn-outline" href="${ctx}/ProfileServlet">View all profiles</a>
        <a class="btn btn-grey" href="${ctx}/index.jsp">Add another</a>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>
