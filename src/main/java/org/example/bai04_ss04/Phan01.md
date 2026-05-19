Phần 1 – Phân tích lỗi

Junior dev viết:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId,
@RequestBody Product p) {
...
}
Lỗi 1 — Dùng sai HTTP Method

Đang cập nhật sản phẩm nhưng lại dùng:

@PostMapping

Trong RESTful API:

POST → tạo mới resource
PUT → cập nhật resource

Vì nghiệp vụ là:

Cập nhật sản phẩm theo ID

nên phải dùng:

@PutMapping
Lỗi 2 — Endpoint không RESTful đầy đủ

Khai báo:
/products/{productId}

không sai hoàn toàn, nhưng thiếu versioning/API prefix.

Theo yêu cầu chuẩn:

/api/v1/products/{productId}

Điều này giúp:
quản lý version API
dễ bảo trì
tránh conflict endpoint