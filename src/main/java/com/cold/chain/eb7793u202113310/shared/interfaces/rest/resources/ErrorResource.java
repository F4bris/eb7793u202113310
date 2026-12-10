package com.cold.chain.eb7793u202113310.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Error response")
public record ErrorResource(
        @Schema(example = "409") int status,
        @Schema(example = "Charging station is unavailable.") String message) {
}