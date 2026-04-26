package demo.personaltodo.dto;

import demo.personaltodo.model.Priority;
import demo.personaltodo.model.Status;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
public class TodoDto {
    private Long id;

    @NotBlank(message = "Tên công việc không được để trống")
    private String title;

    @NotNull(message = "Hạn công việc không được để trống")
    @FutureOrPresent(message = "Hạn công việc không hợp lệ")
    private LocalDate dueDate;

    @NotNull(message = "Trạng thái không được để trống")
    private Status status;

    @NotNull(message = "Mức độ ưu tiên không được để trống")
    private Priority priority;
}