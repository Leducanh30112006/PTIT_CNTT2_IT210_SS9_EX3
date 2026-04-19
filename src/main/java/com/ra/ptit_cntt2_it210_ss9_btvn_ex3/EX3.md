1. Lựa chọn công cụ: Cookie hay Session?
   Lựa chọn: Cookie.

Tại sao không dùng Session? * Session thường được lưu trữ trên bộ nhớ đệm của Server và định danh qua một ID được xóa khi trình duyệt đóng lại (Session Cookie). Nó không đáp ứng được yêu cầu "lưu trữ 30 ngày kể cả khi tắt máy".

Cookie cho phép thiết lập thời hạn hết hạn cụ thể (Max-Age hoặc Expires). Khi được lưu xuống ổ cứng của máy khách (Persistent Cookie), nó sẽ tồn tại bền bỉ theo đúng thời gian ta quy định.

2. Giải pháp chống bẫy dữ liệu XSS
   Để ngăn chặn Hacker dùng document.cookie để lấy hoặc sửa đổi dữ liệu qua các đoạn mã độc JavaScript, chúng ta cần sử dụng cờ HttpOnly.

Khi bật cờ này, trình duyệt sẽ hiểu là Cookie này chỉ được dùng để gửi kèm lên Server trong các Request HTTP/HTTPS.

Mọi nỗ lực truy cập vào Cookie này từ phía JavaScript (phía Client) đều sẽ bị trình duyệt chặn lại.