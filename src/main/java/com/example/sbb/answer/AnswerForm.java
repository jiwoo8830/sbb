package com.example.sbb.answer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnswerForm {

    @NotBlank(message = "내용은 필수항목입니다.")
    @Size(min=1, max=200, message = "최소 1자 입니다.")
    private String content;
}