
package com.uptimeops.sample;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicBoolean;

@Component
public class DemoHealthIndicator implements HealthIndicator {

    private final AtomicBoolean failed =
            new AtomicBoolean(false);

    public void simulateFailure() {
        failed.set(true);
    }

    public void resetHealth() {
        failed.set(false);
    }

    @Override
    public Health health() {
        if (failed.get()) {
            return Health.down()
                    .withDetail("reason",
                            "Controlled demo failure")
                    .build();
        }

        return Health.up().build();
    }
}
