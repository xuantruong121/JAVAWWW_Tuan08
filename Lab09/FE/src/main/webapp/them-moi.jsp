<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Thêm điện thoại</title>
</head>
<body>
<jsp:include page="header.jsp" />

<h2>Thêm điện thoại</h2>

<form action="/luu" method="post" enctype="multipart/form-data">
    <div><label>Mã ĐT:</label> <input name="maDT" required></div>
    <div><label>Tên ĐT:</label> <input name="tenDT" required></div>
    <div><label>Năm SX:</label> <input name="namSX" type="number" required></div>
    <div><label>Cấu hình:</label> <input name="cauHinh" required></div>
    <div>
        <label>Nhà cung cấp:</label>
        <select id="maNCC" name="maNCC"></select>
    </div>
    <div><label>Hình ảnh:</label> <input type="file" name="hinhAnhFile"></div>

    <br>
    <a href="/quan-ly">Quay lại</a>
    <button type="submit">Thêm</button>
</form>

<script>
    // Load NCC từ API
    async function loadNCC() {
        const res = await fetch("/api/nhacungcap");
        const data = await res.json();
        const select = document.getElementById("maNCC");
        data.forEach(ncc => {
            const opt = document.createElement("option");
            opt.value = ncc.maNCC;
            opt.textContent = `${ncc.tenNCC} (${ncc.maNCC})`;
            select.appendChild(opt);
        });
    }
    document.addEventListener("DOMContentLoaded", loadNCC);
</script>
</body>
</html>
