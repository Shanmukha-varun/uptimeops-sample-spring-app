
package com.uptimeops.sample;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/demo")
@ConditionalOnProperty(
        name = "demo.failure.enabled",
        havingValue = "true"
)
public class FailureController {

    private final DemoHealthIndicator healthIndicator;

    @Value("${demo.failure.token:}")
    private String demoToken;

    public FailureController(
            DemoHealthIndicator healthIndicator) {
        this.healthIndicator = healthIndicator;
    }

    private boolean isAuthorized(String token) {
        return !demoToken.isBlank()
                && demoToken.equals(token);
    }

    @PostMapping("/fail")
    public ResponseEntity<?> fail(
            @RequestHeader(
                value = "X-Demo-Token",
                defaultValue = ""
            ) String token) {

        if (!isAuthorized(token)) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Access denied"));
        }

        healthIndicator.simulateFailure();

        return ResponseEntity.ok(
                Map.of(
                    "status", "DOWN",
                    "message", "Demo failure triggered"
                )
        );
    }

    @PostMapping("/reset")
    public ResponseEntity<?> reset(
            @RequestHeader(
                value = "X-Demo-Token",
                defaultValue = ""
            ) String token) {

        if (!isAuthorized(token)) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Access denied"));
        }

        healthIndicator.resetHealth();

        return ResponseEntity.ok(
                Map.of(
                    "status", "UP",
                    "message", "Application health restored"
                )
        );
    }
}
