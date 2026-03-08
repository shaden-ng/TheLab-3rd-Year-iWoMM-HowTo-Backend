package backend.api.dto;

import backend.domain.tutorial.Material;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.ArrayList;
import java.util.List;

@ValueObject
public record MaterialDto(String item, String url, double amount) {
    public static MaterialDto fromDomain(Material material) {
        return new MaterialDto(
                material.getItem(),
                material.getUrl(),
                material.getAmount()
        );
    }

    public Material toDomain() {
        return new Material(
                item,
                url,
                amount
        );
    }
}
