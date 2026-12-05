
package com.uptimeops.sample;

import org.springframework.boot.info.BuildProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class VersionController {

    private final BuildProperties buildProperties;

    public VersionController(BuildProperties buildProperties) {
        this.buildProperties = buildProperties;
    }

    @GetMapping("/api/version")
    public Map<String, String> getVersion() {
        return Map.of(
            "application", buildProperties.getName(),
            "version", buildProperties.getVersion(),
            "artifact", buildProperties.getArtifact()
        );
    }
}
