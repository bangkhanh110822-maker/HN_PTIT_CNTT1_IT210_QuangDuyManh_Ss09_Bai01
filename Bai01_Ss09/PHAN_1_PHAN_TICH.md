# Bài 1: Phân Tích "Bệnh Mất Trí Nhớ" của Giỏ Hàng

## Phần 1: Phân Tích Logic - Tại Sao Giỏ Hàng Bị "Mất Trí Nhớ"?
### Nguyên Nhân Gốc Rễ

**Lỗi do cơ chế của HttpServletRequest**

#### Giải Thích Chi Tiết:

1. **HttpServletRequest Scope = REQUEST scope**
   - Mỗi HTTP request từ client được server tạo một object HttpServletRequest riêng
   - Attributes lưu trong request này CHỈ tồn tại trong suốt quá trình xử lý request đó
   - Khi response được gửi về client, request object bị hủy

2. **Redirect tạo REQUEST mới**
   - `redirect:/checkout` không phải forward
   - Client nhận redirect response (HTTP 302)
   - Client gửi NEW request đến /checkout (browser tự động làm)
   - Server tạo NEW request object → old attributes mất hết

3. **So sánh Forward vs Redirect:**
   - **Forward**: Cùng request object, attributes vẫn giữ được
   - **Redirect**: Request object mới, attributes mất
### Tại Sao HttpSession Giải Quyết Được?

- **HttpSession**: Tồn tại cho cả phiên làm việc của user (nhiều requests)
- Session được lưu **server-side** và persist qua multiple requests
- Browser gửi **SessionID** (cookie) mỗi request, server dùng để tìm lại session cũ
- Attributes trong session vẫn giữ nguyên cho đến khi session hết hạn hoặc user logout

**Kết quả**: Giỏ hàng sẽ "nhớ" được sản phẩm qua các requests khác nhau!

---

### Các Bước Cải Thiện (Phần 2)
1. Thay `request.setAttribute()` bằng `session.setAttribute()`
2. Thay `request.getAttribute()` bằng `session.getAttribute()`
3. Giỏ hàng sẽ được giữ trong HttpSession thay vì request attributes
4. Vấn đề "mất trí nhớ" được giải quyết!

