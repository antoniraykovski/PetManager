package com.mdotm.petmanager.mapper;

import com.mdotm.petmanager.dto.PetDTO;
import com.mdotm.petmanager.entity.Pet;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {
    public PetDTO toDTO(Pet pet) {
        PetDTO dto = new PetDTO();
        dto.setId(pet.getId());
        dto.setName(pet.getName());
        dto.setSpecies(pet.getSpecies());
        dto.setAge(pet.getAge());
        dto.setOwnerName(pet.getOwnerName());
        return dto;
    }

    public Pet toEntity(PetDTO dto) {
        Pet pet = new Pet();
        pet.setId(dto.getId());
        pet.setName(dto.getName());
        pet.setSpecies(dto.getSpecies());
        pet.setAge(dto.getAge());
        pet.setOwnerName(dto.getOwnerName());
        return pet;
    }
}
