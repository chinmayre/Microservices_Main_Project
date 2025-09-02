package com.cybage.CBT.userProfile.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(
        name = "Response",
        description = "Schema to hold the Response Information"
)
@Data
public class ResponseDto {
    @Schema(
            description = "Status code for the Response", example = "200"
    )
    private String statusCode;
    @Schema(
            description = "Status Message for the Response", example = "Success!"
    )
    private String statusMessage;
    @Schema(
            description = "Status Object of the Response"
    )
    private Object responseBody;

    public ResponseDto(String statusCode, String statusMessage, Object responseBody) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.responseBody = responseBody;
    }

    public ResponseDto() {
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public Object getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(Object responseBody) {
        this.responseBody = responseBody;
    }
}
