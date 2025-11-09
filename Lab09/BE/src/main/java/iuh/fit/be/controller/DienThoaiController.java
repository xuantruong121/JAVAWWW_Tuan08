    package iuh.fit.be.controller;

    import iuh.fit.be.entity.DienThoai;
    import iuh.fit.be.entity.NhaCungCap;
    import iuh.fit.be.repository.DienThoaiRepository;
    import iuh.fit.be.repository.NhaCungCapRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.beans.factory.annotation.Value;
    import org.springframework.util.StringUtils;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.web.multipart.MultipartFile;

    import java.io.IOException;
    import java.io.InputStream;
    import java.nio.file.*;
    import java.util.List;

    @RestController
    @RequestMapping("/api/dienthoai")
    @CrossOrigin(origins = "http://localhost:8081") // ✅ FE chạy ở port 8081
    public class DienThoaiController {

        @Autowired
        private DienThoaiRepository dienThoaiRepository;

        @Autowired
        private NhaCungCapRepository nhaCungCapRepository;

        @Value("${file.upload-dir}")
        private String uploadDir;

        /** ✅ Lấy tất cả điện thoại (GET) */
        @GetMapping
        public List<DienThoai> getAll(@RequestParam(value = "maNCC", required = false) String maNCC) {
            if (maNCC != null && !maNCC.trim().isEmpty()) {
                return dienThoaiRepository.findByNhaCungCap_MaNCC(maNCC);
            }
            return dienThoaiRepository.findAll();
        }

        /** ✅ Lấy 1 điện thoại theo id (GET) */
        @GetMapping("/{id}")
        public DienThoai getById(@PathVariable String id) {
            return dienThoaiRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy điện thoại ID: " + id));
        }

        /** ✅ Thêm mới (POST) */
        @PostMapping(consumes = {"multipart/form-data"})
        public DienThoai create(@RequestParam("maNCC") String maNCC,
                                @RequestParam("maDT") String maDT,
                                @RequestParam("tenDT") String tenDT,
                                @RequestParam("namSX") int namSX,
                                @RequestParam("cauHinh") String cauHinh,
                                @RequestParam(value = "hinhAnhFile", required = false) MultipartFile file) throws IOException {

            NhaCungCap ncc = nhaCungCapRepository.findById(maNCC)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid NCC Id: " + maNCC));

            DienThoai dienThoai = new DienThoai();
            dienThoai.setMaDT(maDT);
            dienThoai.setTenDT(tenDT);
            dienThoai.setNamSX(namSX);
            dienThoai.setCauHinh(cauHinh);
            dienThoai.setNhaCungCap(ncc);

            // ✅ Xử lý upload ảnh
            if (file != null && !file.isEmpty()) {
                String fileName = StringUtils.cleanPath(file.getOriginalFilename());
                dienThoai.setHinhAnh(fileName);
                saveFile(fileName, file);
            }

            return dienThoaiRepository.save(dienThoai);
        }

        /** ✅ Cập nhật (PUT) */
        @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
        public DienThoai update(@PathVariable String id,
                                @RequestParam(value = "maNCC", required = false) String maNCC,
                                @RequestParam(value = "tenDT", required = false) String tenDT,
                                @RequestParam(value = "namSX", required = false) Integer namSX,
                                @RequestParam(value = "cauHinh", required = false) String cauHinh,
                                @RequestParam(value = "hinhAnhFile", required = false) MultipartFile file) throws IOException {

            DienThoai existing = dienThoaiRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy điện thoại ID: " + id));

            if (tenDT != null && !tenDT.isEmpty()) existing.setTenDT(tenDT);
            if (namSX != null) existing.setNamSX(namSX);
            if (cauHinh != null && !cauHinh.isEmpty()) existing.setCauHinh(cauHinh);

            if (maNCC != null && !maNCC.isEmpty()) {
                NhaCungCap ncc = nhaCungCapRepository.findById(maNCC)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid NCC Id: " + maNCC));
                existing.setNhaCungCap(ncc);
            }

            if (file != null && !file.isEmpty()) {
                String fileName = StringUtils.cleanPath(file.getOriginalFilename());
                existing.setHinhAnh(fileName);
                saveFile(fileName, file);
            }

            return dienThoaiRepository.save(existing);
        }

        /** ✅ Xóa (DELETE) */
        @DeleteMapping("/{id}")
        public void delete(@PathVariable String id) {
            dienThoaiRepository.deleteById(id);
        }

        /** 📂 Hàm tiện ích lưu file upload */
        private void saveFile(String fileName, MultipartFile file) throws IOException {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

            try (InputStream inputStream = file.getInputStream()) {
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }
