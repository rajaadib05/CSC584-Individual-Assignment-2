<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (request.getAttribute("loaded") == null) {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
        return;
    }
    pageContext.setAttribute("pageTitle", "All Profiles");
    pageContext.setAttribute("activeNav", "list");
    pageContext.setAttribute("pageWidth", "");
%>
<%@ include file="/WEB-INF/includes/header.jspf" %>

<%-- ===== Search + Filter ===== --%>
<div class="card">
    <h1>Student Profiles</h1>
    <p class="subtitle">Search by Student ID or name, or filter by programme and hobby.</p>

    <form action="${ctx}/ProfileServlet" method="get" class="filters">
        <input type="hidden" name="action" value="list">

        <div class="form-group">
            <label for="q">Search</label>
            <input type="text" id="q" name="q" placeholder="Type an ID or a name" value="<c:out value='${param.q}'/>">
        </div>
        <div class="form-group">
            <label for="searchBy">Search in</label>
            <select id="searchBy" name="searchBy">
                <option value="all"  ${param.searchBy == 'all'  || empty param.searchBy ? 'selected' : ''}>ID and name</option>
                <option value="id"   ${param.searchBy == 'id'   ? 'selected' : ''}>Student ID</option>
                <option value="name" ${param.searchBy == 'name' ? 'selected' : ''}>Name</option>
            </select>
        </div>
        <div class="form-group">
            <label for="programme">Programme</label>
            <select id="programme" name="programme">
                <option value="">All programmes</option>
                <c:forEach var="pr" items="${programmes}">
                    <option value="<c:out value='${pr}'/>" ${param.programme == pr ? 'selected' : ''}><c:out value="${pr}" /></option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label for="hobby">Hobby</label>
            <input type="text" id="hobby" name="hobby" placeholder="e.g. Football" value="<c:out value='${param.hobby}'/>">
        </div>
        <div class="filter-buttons">
            <button type="submit" class="btn">Apply</button>
            <a href="${ctx}/ProfileServlet" class="btn btn-outline">Reset</a>
        </div>
    </form>
</div>

<%-- ===== Results ===== --%>
<div class="card">
    <c:choose>
        <c:when test="${empty profiles}">
            <div class="empty">
                <c:choose>
                    <c:when test="${isFiltered}">
                        <h2>No profiles match your search</h2>
                        <p>Check the spelling or loosen the filters.</p>
                        <a href="${ctx}/ProfileServlet" class="btn btn-outline">Clear search and filters</a>
                    </c:when>
                    <c:otherwise>
                        <h2>No profiles yet</h2>
                        <p>Add the first student profile to get started.</p>
                        <a href="${ctx}/index.jsp" class="btn">Add a profile</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:when>

        <c:otherwise>
            <div class="toolbar">
                <span class="count">
                    <c:choose>
                        <c:when test="${isFiltered}">Showing ${fn:length(profiles)} of ${totalCount} profiles</c:when>
                        <c:otherwise>${totalCount} ${totalCount == 1 ? 'profile' : 'profiles'}</c:otherwise>
                    </c:choose>
                </span>
                <div class="view-toggle" role="group" aria-label="Choose layout">
                    <button type="button" data-view="table" class="on">Table</button>
                    <button type="button" data-view="cards">Cards</button>
                </div>
            </div>

            <div id="results">
                <%-- Table layout --%>
                <div class="table-wrap">
                    <table>
                        <thead>
                            <tr><th>Name</th><th>Student ID</th><th>Programme</th><th>Email</th><th>Hobbies</th><th>Actions</th></tr>
                        </thead>
                        <tbody>
                        <c:forEach var="p" items="${profiles}">
                            <tr>
                                <td>
                                    <div class="person">
                                        <div class="avatar sm"><c:out value="${fn:toUpperCase(fn:substring(p.name, 0, 1))}" /></div>
                                        <c:out value="${p.name}" />
                                    </div>
                                </td>
                                <td><span class="badge"><c:out value="${p.studentID}" /></span></td>
                                <td><c:out value="${p.programme}" /></td>
                                <td><c:out value="${p.email}" /></td>
                                <td>
                                    <c:forEach var="h" items="${fn:split(p.hobbies, ',')}">
                                        <c:if test="${not empty fn:trim(h)}"><span class="chip"><c:out value="${fn:trim(h)}" /></span></c:if>
                                    </c:forEach>
                                </td>
                                <td>
                                    <div class="actions">
                                        <a class="btn btn-sm btn-outline" href="${ctx}/ProfileServlet?action=view&amp;id=<c:out value='${p.studentID}'/>">View</a>
                                        <a class="btn btn-sm" href="${ctx}/ProfileServlet?action=edit&amp;id=<c:out value='${p.studentID}'/>">Edit</a>
                                        <form class="inline-form" action="${ctx}/ProfileServlet" method="post"
                                              data-confirm="Delete the profile for ${fn:escapeXml(p.name)}? This cannot be undone.">
                                            <input type="hidden" name="action" value="delete">
                                            <input type="hidden" name="studentID" value="<c:out value='${p.studentID}'/>">
                                            <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>

                <%-- Card layout --%>
                <div class="grid">
                    <c:forEach var="p" items="${profiles}">
                        <article class="mini">
                            <div class="mini-head">
                                <div class="avatar sm"><c:out value="${fn:toUpperCase(fn:substring(p.name, 0, 1))}" /></div>
                                <div>
                                    <strong><c:out value="${p.name}" /></strong>
                                    <span class="badge"><c:out value="${p.studentID}" /></span>
                                </div>
                            </div>
                            <div class="meta"><c:out value="${p.programme}" /><br><c:out value="${p.email}" /></div>
                            <div>
                                <c:forEach var="h" items="${fn:split(p.hobbies, ',')}">
                                    <c:if test="${not empty fn:trim(h)}"><span class="chip"><c:out value="${fn:trim(h)}" /></span></c:if>
                                </c:forEach>
                            </div>
                            <p class="intro"><c:out value="${p.introduction}" /></p>
                            <div class="actions">
                                <a class="btn btn-sm btn-outline" href="${ctx}/ProfileServlet?action=view&amp;id=<c:out value='${p.studentID}'/>">View</a>
                                <a class="btn btn-sm" href="${ctx}/ProfileServlet?action=edit&amp;id=<c:out value='${p.studentID}'/>">Edit</a>
                                <form class="inline-form" action="${ctx}/ProfileServlet" method="post"
                                      data-confirm="Delete the profile for ${fn:escapeXml(p.name)}? This cannot be undone.">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="studentID" value="<c:out value='${p.studentID}'/>">
                                    <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                                </form>
                            </div>
                        </article>
                    </c:forEach>
                </div>
            </div>
        </c:otherwise>
    </c:choose>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>
