package com.docuMindAI.Project.GlobalHandlers;

import lombok.Data;
import org.springframework.http.HttpStatus;


import java.time.LocalDateTime;

@Data
public class ApiError {
    private String message;
    private HttpStatus httpstatus;
    private LocalDateTime timestamp;

    public ApiError(String message,HttpStatus status) {
        this.message = message;
        this.httpstatus = status;
        this.timestamp = LocalDateTime.now();
    }

}
