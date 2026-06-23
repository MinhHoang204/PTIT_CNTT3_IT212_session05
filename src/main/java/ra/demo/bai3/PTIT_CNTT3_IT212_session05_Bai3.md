### 1. Phân tích các lỗ hổng nghiêm trọng của mã nguồn ban đầu
## Lỗ hổng 1: Null Pointer Exception
Account from = accountRepository.findById(fromAccountId).orElse(null); 
Account to = accountRepository.findById(toAccountId).orElse(null);
Nếu tài khoản không tồn tại: from == null
hoặc to == null thì: from.setBalance(...)
sẽ gây: NullPointerException

## Lỗ hổng 2: Không kiểm tra số tiền âm
Logic bị đảo ngược hoàn toàn

## Lỗ hổng 3: Không kiểm tra số dư
Cho phép số dư âm ngoài ý muốn.

## Lỗ hổng 4: Không có Transaction
Giả sử: accountRepository.save(from); thành công.
Nhưng: accountRepository.save(to); bị lỗi Database.
Kết quả:
Tài khoản A bị trừ tiền
Tài khoản B không nhận tiền
=> Mất tiền.

## Lỗ hổng 5: Không xử lý Exception
Không có: try-catch
Không có: Custom Exception
=> Khó kiểm soát lỗi nghiệp vụ.

## Lỗ hổng 6: Không có Logging
Production cần log:
* Người chuyển
* Người nhận
* Số tiền
* Thời gian
* Trạng thái
Code hiện tại hoàn toàn không có log.

### 2. Chuỗi Prompt cải tiến đầu ra
## Vòng 1 - Robustness
Bạn là Senior Java Developer. Hãy refactor đoạn code chuyển tiền sau.
Yêu cầu: 
1. Kiểm tra tài khoản nguồn và đích có tồn tại hay không.
2. Kiểm tra số tiền chuyển phải lớn hơn 0. 
3. Kiểm tra số dư tài khoản nguồn phải đủ.
4. Tạo các Custom Exception:
5. Không được để phát sinh NullPointerException.

##  Vòng 2 - Maintainability & Clean Code
Yêu cầu: 
1. Sử dụng Spring Boot.
2. Thêm @Transactional cho phương thức transfer. 
3. Sử dụng Lombok:
- @RequiredArgsConstructor 
- @Slf4j
4. Log các sự kiện: 
- Bắt đầu chuyển tiền 
- Chuyển thành công 
- Chuyển thất bại 
5. Đảm bảo tuân thủ nguyên tắc Clean Code.

## Vòng 3 - Context-specific Tuning
Yêu cầu: 
1. Không trả về void. 
2. Tạo DTO: TransactionResult
   Bao gồm: 
- success 
- message 
- fromAccountId 
- toAccountId 
- amount
3. Trả về TransactionResult sau khi chuyển tiền.