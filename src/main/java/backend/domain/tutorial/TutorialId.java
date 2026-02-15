package backend.domain.tutorial;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record TutorialId(UUID id) {

}
