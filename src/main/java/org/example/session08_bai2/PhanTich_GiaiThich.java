package org.example.session08_bai2;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ModelAttribute;

import javax.swing.*;

public class PhanTich_GiaiThich {
}

// vấn đề hiện tại trong code mẫu nằm ở thứ tự tham số
//BindingResult phải đứng ngay
//liền sau đối số được @Valid — không được có bất kỳ tham số nào chen vào giữa!
// nếu sai thứ tự thì sẽ
/*Spring nhận POST request
        ↓
@Valid kích hoạt → phát hiện age=16 → có lỗi!
        ↓
Spring tìm BindingResult ngay sau @ModelAttribute
        ↓
Thấy "Model model" chen vào giữa → KHÔNG tìm thấy BindingResult
        ↓
Spring không biết đổ lỗi vào đâu
        ↓
Ném thẳng MethodArgumentNotValidException
        ↓
                 Trang trắng bốc lỗi 400 Bad Request */