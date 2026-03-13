package backend.api.dto;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record SignedUrlDto(
    String signedUrl,
    String publicUrl
) {}