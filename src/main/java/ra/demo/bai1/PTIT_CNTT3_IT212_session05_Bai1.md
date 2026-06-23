Phương án B áp dụng đầy đủ tư duy Chain-of-Thought (CoT) và gần như đáp ứng trọn vẹn 5 thành phần của một Prompt chất 
lượng cao:

Thành phần	                                Thể hiện trong phương án B
Role (Vai trò)	                    "Java Developer chuyên nghiệp kiêm chuyên gia tài chính"
Task (Nhiệm vụ)         	        Xây dựng class Java tính thuế TNCN lũy tiến
Context (Bối cảnh)	                Có đầy đủ quy định giảm trừ, bảo hiểm, biểu thuế
Constraint (Ràng buộc)	            Java 17, BigDecimal, tránh sai số làm tròn
Output Format (Định dạng đầu ra)	Phân tích từng bước → Dry-run → Sinh code

## Phân tích theo nguyên tắc Chain-of-Thought (CoT)
1. Buộc AI suy luận từng bước
Prompt B không yêu cầu viết code ngay mà yêu cầu:
# Bước 1:
Phân tích:
Thu nhập tính thuế
= Tổng thu nhập
- Giảm trừ bản thân
- Giảm trừ người phụ thuộc
- Bảo hiểm
# Bước 2
AI phải liệt kê rõ từng bậc:
5 triệu đầu tiên × 5%
5 triệu tiếp theo × 10%
8 triệu tiếp theo × 15%
...
Điều này giúp tránh lỗi tính sai thuế lũy tiến.
# Bước 3
Dry-run bằng tay.

2. Giảm nguy cơ lỗi ranh giới bậc thuế
Prompt B yêu cầu AI: Liệt kê công thức tính cho từng bậc thuế riêng lẻ
Nhờ đó AI phải kiểm tra chính xác:
* Mốc bắt đầu
* Mốc kết thúc
* Phần thu nhập thuộc từng bậc
=> Giảm đáng kể nguy cơ sai logic.

3. Kiểm soát sai số tiền tệ
Prompt B quy định: Sử dụng BigDecimal
Điều này đặc biệt quan trọng với nghiệp vụ tài chính.

## Vì sao loại phương án A?
Prompt A: Hãy viết hàm Java tính thuế thu nhập cá nhân lũy tiến theo biểu thuế Việt Nam hiện hành. Hãy tối ưu nhất.
Nhược điểm: 
* Không có Chain-of-Thought.
* Không yêu cầu phân tích từng bước.
* Không yêu cầu BigDecimal.
* Không có test case kiểm chứng.
* Từ "tối ưu nhất" quá mơ hồ.
Nguy cơ:
* Sai công thức.
* Sai ranh giới bậc thuế.
* Sai số tiền tệ.

## Vì sao loại phương án C?
Prompt C: Hãy đóng vai Senior Developer. Hãy viết class Java tính thuế TNCN lũy tiến sử dụng Java Stream API song song để tính
toán cực nhanh.
Nhược điểm
* Tối ưu sai mục tiêu.
* Bài toán chỉ có 7 bậc thuế nên không cần song song hóa.
* Tăng độ phức tạp.
* Không có CoT.
* Không có bước Dry-run.
* Không tập trung vào độ chính xác.