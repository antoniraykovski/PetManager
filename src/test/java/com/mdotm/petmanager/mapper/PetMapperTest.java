package com.mdotm.petmanager.mapper;

import com.mdotm.petmanager.dto.PetDTO;
import com.mdotm.petmanager.entity.Pet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class PetMapperTest {

    @Spy
    private PetMapper petMapper;

    @Test
    void testToDTO() {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setName("rex");
        pet.setSpecies("dog");
        pet.setAge(1);
        pet.setOwnerName("bob");

        PetDTO dto = petMapper.toDTO(pet);

        assertEquals(pet.getId(), dto.getId());
        assertEquals(pet.getName(), dto.getName());
        assertEquals(pet.getSpecies(), dto.getSpecies());
        assertEquals(pet.getAge(), dto.getAge());
        assertEquals(pet.getOwnerName(), dto.getOwnerName());
    }

    @Test
    void testToEntity() {
        PetDTO dto = new PetDTO();
        dto.setId(2L);
        dto.setName("tom");
        dto.setSpecies("cat");
        dto.setAge(5);
        dto.setOwnerName("jenny");

        Pet pet = petMapper.toEntity(dto);

        assertEquals(dto.getId(), pet.getId());
        assertEquals(dto.getName(), pet.getName());
        assertEquals(dto.getSpecies(), pet.getSpecies());
        assertEquals(dto.getAge(), pet.getAge());
        assertEquals(dto.getOwnerName(), pet.getOwnerName());
    }
}