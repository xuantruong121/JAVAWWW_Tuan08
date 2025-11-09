package iuh.fit.fe.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import iuh.fit.fe.model.DienThoai;
import iuh.fit.fe.model.NhaCungCap;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(name = "DanhSachServlet", urlPatterns = {"/danh-sach"})
public class DanhSachServlet extends HttpServlet {

    private static final String API_DIEN_THOAI = "http://localhost:8080/api/dienthoai";
    private static final String API_NHA_CUNG_CAP = "http://localhost:8080/api/nhacungcap";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String maNCC = request.getParameter("maNCC");
        String apiDienThoaiUrl = API_DIEN_THOAI;

        // ✅ Thêm query lọc nếu có mã NCC
        if (maNCC != null && !maNCC.isEmpty()) {
            apiDienThoaiUrl += "?maNCC=" + URLEncoder.encode(maNCC, StandardCharsets.UTF_8);
        }

        ObjectMapper mapper = new ObjectMapper();

        /* ---------------------------------------------------
         * ✅ GỌI API LẤY DANH SÁCH ĐIỆN THOẠI
         * --------------------------------------------------- */
        URL urlDT = new URL(apiDienThoaiUrl);
        HttpURLConnection connDT = (HttpURLConnection) urlDT.openConnection();
        connDT.setRequestMethod("GET");
        connDT.setRequestProperty("Accept", "application/json");

        String jsonDT;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connDT.getInputStream(), StandardCharsets.UTF_8))) {
            jsonDT = reader.lines().collect(Collectors.joining());
        }
        connDT.disconnect();

        List<DienThoai> listDienThoai = mapper.readValue(jsonDT, new TypeReference<List<DienThoai>>() {});

        /* ---------------------------------------------------
         * ✅ GỌI API LẤY DANH SÁCH NHÀ CUNG CẤP
         * --------------------------------------------------- */
        URL urlNCC = new URL(API_NHA_CUNG_CAP);
        HttpURLConnection connNCC = (HttpURLConnection) urlNCC.openConnection();
        connNCC.setRequestMethod("GET");
        connNCC.setRequestProperty("Accept", "application/json");

        String jsonNCC;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connNCC.getInputStream(), StandardCharsets.UTF_8))) {
            jsonNCC = reader.lines().collect(Collectors.joining());
        }
        connNCC.disconnect();

        List<NhaCungCap> listNhaCungCap = mapper.readValue(jsonNCC, new TypeReference<List<NhaCungCap>>() {});

        /* ---------------------------------------------------
         * ✅ GỬI DỮ LIỆU SANG JSP
         * --------------------------------------------------- */
        request.setAttribute("listDienThoai", listDienThoai);
        request.setAttribute("listNCC", listNhaCungCap);
        request.setAttribute("maNCC", maNCC);

        // ✅ Forward tới JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("danh-sach.jsp");
        dispatcher.forward(request, response);
    }
}
