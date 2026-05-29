# PHÂN TÍCH BÀI TOÁN

## Vấn đề hiện tại

Trong `SecurityAspect`, hệ thống dùng `@Before Advice` để kiểm tra quyền người dùng trước khi gọi phương thức `add*`.

Tuy nhiên khi user không có quyền, chương trình chỉ:

```java
System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");
```

Sau đó phương thức gốc vẫn tiếp tục thực thi.

Ví dụ:

```java
productService.addProduct(...)
```

vẫn được chạy thành công dù user không phải ADMIN.

---

## Nguyên nhân

`@Before Advice` chỉ chạy trước method mục tiêu.

Nếu bên trong advice:

* không ném exception
* không chặn luồng chạy

thì Spring AOP sẽ tiếp tục gọi method gốc bình thường.

Lệnh `System.out.println()` chỉ có tác dụng ghi log ra màn hình, hoàn toàn không ảnh hưởng đến luồng thực thi của chương trình.

---

## Cách xử lý đúng

Khi phát hiện user không có quyền:

* phải ném ra Exception
* ví dụ:

    * `RuntimeException`
    * `AccessDeniedException`

Khi exception được ném ra:

* luồng chương trình bị ngắt ngay lập tức
* method gốc sẽ KHÔNG được gọi nữa

---

## Ý nghĩa của giải pháp

Giải pháp này giúp:

* chặn truy cập trái phép đúng cách
* đảm bảo tính bảo mật
* tránh việc logic nghiệp vụ vẫn chạy dù user không đủ quyền
* tách riêng logic phân quyền khỏi business logic bằng AOP
