package com.manaBazar.utility;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse {

    private int responseCode;

    private String status;

    private String message;

    private Object data;

    public ApiResponse() {
    }

    public ApiResponse(int responseCode, String status, String message, Object data) {
        this.responseCode = responseCode;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public ApiResponse(int responseCode, String status, Object data) {
        this.responseCode = responseCode;
        this.status = status;
        this.data = data;
    }

    public ApiResponse(String status, String message, Object data) {

        this.status = status;
        this.message = message;
        this.data = data;
    }

    public ApiResponse(String status, String message) {
        super();
        this.status = status;
        this.message = message;
    }

}
