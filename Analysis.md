Phần 1 – Lý thuyết
Thiết kế API phù hợp

Vì hệ thống cần tạo mới đơn hàng và server sẽ tự sinh orderId, endpoint phù hợp là:

POST /api/v1/orders

Dữ liệu được gửi trong body của request dưới dạng JSON.

Ví dụ request:

POST /api/v1/orders
Content-Type: application/json
{
"customerName": "Nguyen Van A",
"address": "Ha Noi",
"productId": "P1001",
"quantity": 2
}

Ví dụ response:

{
"orderId": "ORD001",
"customerName": "Nguyen Van A",
"address": "Ha Noi",
"productId": "P1001",
"quantity": 2
}
So sánh POST và PUT
Tiêu chí	POST	PUT
Mục đích	Tạo tài nguyên mới	Cập nhật hoặc thay thế tài nguyên đã tồn tại
URI thường dùng	/api/v1/orders	/api/v1/orders/{id}
Ai tạo ID	Server tự sinh ID	Client thường biết trước ID
Idempotent	Không	Có
Gửi nhiều lần cùng dữ liệu	Có thể tạo nhiều order mới	Chỉ cập nhật cùng một tài nguyên
Khi nào dùng	Khi cần tạo mới dữ liệu	Khi cập nhật dữ liệu đã có
Giải thích Idempotent
POST không idempotent

Ví dụ:

POST /api/v1/orders

Nếu gửi request này 3 lần:

{
"customerName": "Nguyen Van A",
"productId": "P1001",
"quantity": 2
}

Hệ thống có thể tạo:

ORD001
ORD002
ORD003

→ Mỗi lần gửi tạo ra tài nguyên mới.

PUT là idempotent

Ví dụ:

PUT /api/v1/orders/ORD001

Dù gửi 1 lần hay nhiều lần với cùng dữ liệu thì order ORD001 vẫn chỉ có một trạng thái cuối cùng.

→ Không tạo thêm tài nguyên mới.

Giải thích tình huống tranh luận
Ý kiến của đồng nghiệp A

“Dùng PUT /api/v1/orders vì chúng ta đang đưa dữ liệu lên server.”

Ý này chưa đúng vì:

Cả POST và PUT đều dùng để gửi dữ liệu lên server.
Việc “gửi dữ liệu” không quyết định HTTP Method.
Ý kiến của đồng nghiệp B

“Phải dùng POST /api/v1/orders vì chúng ta đang tạo tài nguyên mới.”

Đây là cách dùng đúng theo RESTful API vì:

Đang tạo mới Order
Server tự sinh orderId
Client chưa biết ID của tài nguyên trước khi tạo
Kết luận

Đồng nghiệp B đúng.

API phù hợp là:

POST /api/v1/orders

Vì:

Đây là thao tác tạo mới tài nguyên
Server tự sinh orderId
POST phù hợp cho create operation trong RESTful API