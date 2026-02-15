package backend.domain.user;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record UserId(UUID id) {

}
