package kz.zhyldam.platform.common.error;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Filed validation error")
public record FieldErrorResponse(

        @Schema(description = "Filed name", example = "price")
        String filed,

        @Schema(description = "Validation message", example = "Price must be greater that 0")
        String message,

        @Schema(description = "Rejected value", example = "-100")
        Object rejectedValue

) {
}
