package org.example.session08_bai2.dto;



import jakarta.validation.constraints.*;

public class EmployeeDto {

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    // Dùng Integer (wrapper) thay vì int (primitive)
    // để @NotNull hoạt động được — int không bao giờ null!
    @NotNull(message = "Tuổi không được để trống")
    @Min(value = 18, message = "Tuổi phải từ 18 trở lên")
    @Max(value = 60, message = "Tuổi không được vượt quá 60")
    private Integer age;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
