package backend.domain.video;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record PlaybackId(UUID id) {
}
