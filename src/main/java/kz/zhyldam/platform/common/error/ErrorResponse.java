package kz.zhyldam.platform.common.error;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Common API error response")
public record ErrorResponse(

        @Schema(description = "Error code", example = "PRODUCT_NOT_FOUND")
        String code,

        @Schema(description = "Human-readable error message", example = "Product with id 10 not found")
        String message,

        @Schema(description = "Request path", example = "/api/products/10")
        String path,

        @Schema(description = "Error timestamp")
        LocalDateTime timestamp,

        @Schema(description = "Filed validation errors")
        List<FieldErrorResponse> filedErrors
) {

    public static ErrorResponse of(String code, String message, String path) {
        return new ErrorResponse(
                code,
                message,
                path,
                LocalDateTime.now(),
                List.of()
        );
    }

    public static ErrorResponse validation(String message, String path, List<FieldErrorResponse> filedErrors) {
        return new ErrorResponse(
                "VALIDATION_ERROR",
                message,
                path,
                LocalDateTime.now(),
                filedErrors
        );
    }
}
