package com.cold.chain.eb7793u202113310.shared.interfaces.rest.transform;

import com.cold.chain.eb7793u202113310.shared.application.result.ApplicationError;
import com.cold.chain.eb7793u202113310.shared.application.result.Result;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class ResponseEntityAssembler {

    private final ErrorResourceAssembler errorResourceAssembler;

    public ResponseEntityAssembler(ErrorResourceAssembler errorResourceAssembler) {
        this.errorResourceAssembler = errorResourceAssembler;
    }

    public <T, R> ResponseEntity<?> toResponseEntityFromResult(
            Result<T, ApplicationError> result,
            Function<T, R> successResourceAssembler,
            HttpStatusCode successStatus) {
        return switch (result) {
            case Result.Success<T, ApplicationError> success ->
                    new ResponseEntity<>(successResourceAssembler.apply(success.value()), successStatus);
            case Result.Failure<T, ApplicationError> failure ->
                    errorResourceAssembler.toResponse(failure.error());
        };
    }
}