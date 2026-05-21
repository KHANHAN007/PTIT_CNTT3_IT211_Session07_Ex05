Client
  ↓
Controller: nhận request
  ↓
AOP: kiểm tra dữ liệu, chặn giao dịch rủi ro, ghi log
  ↓
Service: chỉ xử lý logic giao dịch chính
  ↓
GlobalExceptionHandler: gom lỗi thành JSON