package re.exam.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequestDTO {
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @NotBlank(message = "Phòng ban không được để trống")
    private String department;

    @NotNull(message = "Lương không được để trống")
    @DecimalMin(value = "0.01", message = "Lương phải lớn hơn 0")
    private Double salary;
}
