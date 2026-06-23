Prompt thô: Tôi muốn viết hàm gửi email bất đồng bộ trong Spring Boot, viết code cho tôi.
Hạn chế của Prompt thô:
* Ép AI nhảy ngay vào code.
* Thường chỉ đề xuất @Async của Spring Boot.
* Không đánh giá khả năng mở rộng hệ thống.
* Không xem xét tải thực tế 1 triệu người dùng.
* Không phân tích rủi ro khi hệ thống tăng tải.
* Không so sánh các kiến trúc khác nhau.

## Prompt sau khi tối ưu: 
Hãy đóng vai trò Software Architect và Senior Java Developer có kinh nghiệm thiết kế hệ thống phân tán quy mô lớn.
Bối cảnh:
Tôi đang xây dựng Notification Service trên Spring Boot để gửi Email và SMS cho khoảng 1.000.000 người dùng khi có chương 
trình khuyến mãi. Nếu thực hiện gửi đồng bộ (Synchronous) ngay trong API request thì hệ thống có nguy cơ Timeout, nghẽn 
Thread Pool và giảm hiệu năng toàn hệ thống.
Nhiệm vụ: 
1. Hãy đề xuất ít nhất 3 phương án kiến trúc xử lý bất đồng bộ (Multiple Options).
   Ví dụ:
- Spring Boot @Async + ThreadPoolTaskExecutor 
- Message Queue (RabbitMQ) 
- Apache Kafka 
- Event-Driven Architecture 
- Batch Processing
2. Với mỗi phương án, hãy mô tả: 
- Kiến trúc hoạt động 
- Luồng xử lý 
- Thành phần cần triển khai 
- Độ phức tạp triển khai
3. Hãy lập bảng Trade-offs so sánh:
- Hiệu năng 
- Khả năng mở rộng (Scalability) 
- Độ tin cậy (Reliability) 
- Chi phí vận hành 
- Độ phức tạp triển khai 
- Khả năng Retry 
- Khả năng xử lý 1 triệu thông báo
4. Thực hiện phân tích giả định (What-if Scenario):
   What if #1: Nếu số lượng người dùng tăng từ 1 triệu lên 10 triệu? 
   What if #2: Nếu Email Provider bị chậm hoặc ngừng phản hồi? 
   What if #3: Nếu Notification Service bị restart giữa quá trình gửi? 
   What if #4: Nếu lượng khuyến mãi tăng đột biến vào Black Friday?
5. Đưa ra khuyến nghị cuối cùng: 
- Phương án phù hợp nhất 
- Lý do lựa chọn 
- Kiến trúc đề xuất cho Production