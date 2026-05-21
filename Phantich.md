Controller chỉ nhận request và gọi Service.

AOP chịu trách nhiệm xử lý tác vụ phụ như:
- ghi log giao dịch,
- kiểm tra số tiền âm,
- kiểm tra địa chỉ ví,
- chặn giao dịch lớn hơn 10,000 USD.

Service chỉ giữ logic nghiệp vụ cốt lõi là thực hiện giao dịch.

GlobalExceptionHandler gom toàn bộ exception về JSON chuẩn, không để lộ stack trace ra client.