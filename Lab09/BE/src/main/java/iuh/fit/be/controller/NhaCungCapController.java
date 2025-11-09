package iuh.fit.be.controller;

import iuh.fit.be.entity.NhaCungCap;
import iuh.fit.be.repository.NhaCungCapRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nhacungcap")
@CrossOrigin(origins = "http://localhost:8081") // ✅ FE chạy Tomcat ở port 8081
public class NhaCungCapController {

    @Autowired
    private NhaCungCapRepository nhaCungCapRepository;

    /** ✅ Lấy danh sách tất cả nhà cung cấp */
    @GetMapping
    public List<NhaCungCap> getAll() {
        return nhaCungCapRepository.findAll();
    }

    /** ✅ Lấy 1 nhà cung cấp theo mã */
    @GetMapping("/{id}")
    public NhaCungCap getById(@PathVariable String id) {
        return nhaCungCapRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy nhà cung cấp ID: " + id));
    }

    /** ✅ Thêm mới nhà cung cấp (POST) */
    @PostMapping
    public NhaCungCap create(@RequestBody NhaCungCap nhaCungCap) {
        if (nhaCungCapRepository.existsById(nhaCungCap.getMaNCC())) {
            throw new IllegalArgumentException("❌ Mã NCC đã tồn tại: " + nhaCungCap.getMaNCC());
        }
        return nhaCungCapRepository.save(nhaCungCap);
    }

    /** ✅ Cập nhật nhà cung cấp (PUT) */
    @PutMapping("/{id}")
    public NhaCungCap update(@PathVariable String id, @RequestBody NhaCungCap nhaCungCap) {
        NhaCungCap existing = nhaCungCapRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy NCC: " + id));

        if (nhaCungCap.getTenNCC() != null && !nhaCungCap.getTenNCC().isEmpty()) {
            existing.setTenNCC(nhaCungCap.getTenNCC());
        }
        if (nhaCungCap.getDiaChi() != null && !nhaCungCap.getDiaChi().isEmpty()) {
            existing.setDiaChi(nhaCungCap.getDiaChi());
        }
        if (nhaCungCap.getSoDienThoai() != null && !nhaCungCap.getSoDienThoai().isEmpty()) {
            existing.setSoDienThoai(nhaCungCap.getSoDienThoai());
        }

        return nhaCungCapRepository.save(existing);
    }

    /** ✅ Xóa nhà cung cấp (DELETE) */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        if (!nhaCungCapRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy NCC để xóa: " + id);
        }
        nhaCungCapRepository.deleteById(id);
    }
}
