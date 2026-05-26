Code đang sử dụng phép nối chuỗi (+) trong logging.
Khi logger level bị tắt, Java vẫn phải:
Nối chuỗi
Chuyển kiểu dữ liệu sang String
Tạo object String mới trong bộ nhớ
Điều này làm giảm hiệu năng không cần thiết.
