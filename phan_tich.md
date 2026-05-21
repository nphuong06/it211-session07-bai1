# Phân tích vấn đề

Việc chèn thủ công code đo thời gian bằng `System.currentTimeMillis()` trong mỗi phương thức đã vi phạm nguyên tắc *
*Separation of Concerns (SoC)** và làm giảm tính **Single Responsibility Principle (SRP)**.

## Giải thích

- `TransactionService` đáng lẽ chỉ nên chứa logic nghiệp vụ xử lý giao dịch.
- Tuy nhiên, class hiện tại còn phải đảm nhiệm thêm việc đo hiệu năng và ghi log.
- Điều này làm cho code bị:
    - Lặp lại (Code Duplication)
    - Rối logic (Code Tangling)
    - Khó bảo trì và mở rộng

## Giải pháp

Sử dụng Spring AOP với `@Around Advice` để tách riêng logic đo hiệu năng thành một `Aspect`.

Lợi ích:

- Service sạch hơn
- Dễ bảo trì
- Tái sử dụng tốt
- Áp dụng tự động cho toàn bộ package service