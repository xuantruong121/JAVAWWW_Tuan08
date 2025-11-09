<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<div class="bg-light p-3 mb-4 border-bottom shadow-sm">
    <div class="container d-flex justify-content-between align-items-center">
        <h2 class="m-0 fw-bold text-primary">📱 Quản lý điện thoại</h2>
        <nav>
            <a href="${pageContext.request.contextPath}/danh-sach"
               class="me-3 ${fn:endsWith(pageContext.request.requestURI, '/danh-sach') ? 'fw-bold text-decoration-underline' : ''}">
                Tất cả sản phẩm
            </a>
            <a href="${pageContext.request.contextPath}/them-moi"
               class="me-3 ${fn:endsWith(pageContext.request.requestURI, '/them-moi') ? 'fw-bold text-decoration-underline' : ''}">
                Thêm mới
            </a>
            <a href="${pageContext.request.contextPath}/quan-ly"
               class="${fn:endsWith(pageContext.request.requestURI, '/quan-ly') ? 'fw-bold text-decoration-underline' : ''}">
                Quản lý
            </a>
        </nav>
    </div>
</div>
