<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Danh sách điện thoại</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, sans-serif;
        }
        .container {
            max-width: 1100px;
            margin-top: 40px;
            background: #fff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            font-weight: 600;
            margin-bottom: 20px;
        }
        .table th {
            background-color: #007bff;
            color: white;
            text-align: center;
        }
        .table td {
            vertical-align: middle;
            text-align: center;
        }
        .filter-bar {
            display: flex;
            align-items: center;
            gap: 10px;
            margin-bottom: 20px;
        }
        img {
            border-radius: 8px;
            transition: transform 0.2s ease;
        }
        img:hover {
            transform: scale(1.1);
        }
        .no-data {
            text-align: center;
            padding: 20px;
            color: #999;
        }
    </style>
</head>
<body>

<jsp:include page="/header.jsp" />

<div class="container">
    <h2 class="text-center mb-4">📱 Danh sách điện thoại</h2>

    <!-- 🔍 Bộ lọc -->
    <form action="${pageContext.request.contextPath}/danh-sach" method="GET" class="filter-bar">
        <label for="maNCC" class="form-label mb-0"><strong>Nhà cung cấp:</strong></label>
        <select name="maNCC" id="maNCC" class="form-select form-select-sm" style="width: 250px;">
            <option value="">-- Tất cả --</option>
            <c:forEach var="ncc" items="${listNCC}">
                <option value="${ncc.maNCC}" ${ncc.maNCC == maNCC ? 'selected' : ''}>${ncc.tenNCC}</option>
            </c:forEach>
        </select>
        <button type="submit" class="btn btn-primary btn-sm">Lọc</button>
        <a href="${pageContext.request.contextPath}/danh-sach" class="btn btn-outline-secondary btn-sm">Xóa lọc</a>
    </form>

    <!-- 📋 Bảng hiển thị -->
    <div class="table-responsive">
        <table class="table table-bordered table-hover align-middle">
            <thead>
            <tr>
                <th>Mã</th>
                <th>Tên điện thoại</th>
                <th>Năm</th>
                <th>Cấu hình</th>
                <th>Ảnh</th>
                <th>Nhà cung cấp</th>
            </tr>
            </thead>
            <tbody>
            <c:choose>
                <c:when test="${not empty listDienThoai}">
                    <c:forEach var="dt" items="${listDienThoai}">
                        <tr>
                            <td><span class="badge text-bg-secondary">${dt.maDT}</span></td>
                            <td>${dt.tenDT}</td>
                            <td>${dt.namSX}</td>
                            <td>${dt.cauHinh}</td>
                            <td>
                                <c:if test="${not empty dt.hinhAnh}">
                                    <img src="http://localhost:8080/images/${dt.hinhAnh}" alt="${dt.tenDT}" width="80">
                                </c:if>
                            </td>
                            <td>${dt.nhaCungCap.tenNCC}</td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr><td colspan="6" class="no-data">Không có dữ liệu để hiển thị.</td></tr>
                </c:otherwise>
            </c:choose>
            </tbody>
        </table>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
