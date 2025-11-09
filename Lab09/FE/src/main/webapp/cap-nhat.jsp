<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Cập nhật điện thoại</title>
</head>
<body>
<jsp:include page="header.jsp" />

<h2>Cập nhật điện thoại</h2>

<form action="/luu" method="post" enctype="multipart/form-data">
    <div><label>Mã ĐT:</label> <input name="maDT" value="${dienThoai.maDT}" readonly></div>
    <div><label>Tên ĐT:</label> <input name="tenDT" value="${dienThoai.tenDT}"></div>
    <div><label>Năm SX:</label> <input name="namSX" type="number" value="${dienThoai.namSX}"></div>
    <div><label>Cấu hình:</label> <input name="cauHinh" value="${dienThoai.cauHinh}"></div>

    <div>
        <label>Nhà cung cấp:</label>
        <select id="maNCC" name="maNCC"></select>
    </div>

    <div>
        <label>Hình ảnh hiện tại:</label><br>
        <c:if test="${not empty dienThoai.hinhAnh}">
            <img src="/images/${dienThoai.hinhAnh}" alt="${dienThoai.tenDT}" width="150">
        </c:if>
    </div>
    <div><label>Chọn ảnh mới:</label> <input type="file" name="hinhAnhFile"></div>

    <br>
    <a href="/quan-ly">Quay lại</a>
    <button type="submit">Cập nhật</button>
</form>

<script>
    async function loadNCC() {
        const res = await fetch("/api/nhacungcap");
        const data = await res.json();
        const select = document.getElementById("maNCC");
        const currentNCC = "${dienThoai.nhaCungCap.maNCC}";
        data.forEach(ncc => {
            const opt = document.createElement("option");
            opt.value = ncc.maNCC;
            opt.textContent = `${ncc.tenNCC} (${ncc.maNCC})`;
            if (ncc.maNCC === currentNCC) opt.selected = true;
            select.appendChild(opt);
        });
    }
    document.addEventListener("DOMContentLoaded", loadNCC);
</script>
</body>
</html>
