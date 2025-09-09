package com.mdotm.petmanager.service;

import com.mdotm.petmanager.dto.PetDTO;
import com.mdotm.petmanager.entity.Pet;
import com.mdotm.petmanager.mapper.PetMapper;
import com.mdotm.petmanager.repository.PetRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

    @InjectMocks
    private PetService petService;

    @Mock
    private PetRepository petRepository;

    @Spy
    private PetMapper petMapper;

    @Test
    void testGetAllPets() {
        Pet pet1 = new Pet();
        pet1.setId(1L);
        pet1.setName("tom");

        Pet pet2 = new Pet();
        pet2.setId(2L);
        pet2.setName("rex");

        when(petRepository.findAll()).thenReturn(List.of(pet1, pet2));

        List<PetDTO> allPets = petService.getAllPets();

        assertEquals(2, allPets.size());
        assertEquals("tom", allPets.get(0).getName());
        assertEquals("rex", allPets.get(1).getName());

        verify(petRepository).findAll();
    }

    @Test
    void testGetPetById_Found() {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setName("tom");

        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));

        Optional<PetDTO> result = petService.getPetById(1L);

        assertTrue(result.isPresent());
        assertEquals("tom", result.get().getName());

        verify(petRepository).findById(1L);
    }

    @Test
    void testGetPetById_NotFound() {
        when(petRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<PetDTO> result = petService.getPetById(1L);

        assertTrue(result.isEmpty());

        verify(petRepository).findById(1L);
    }

    @Test
    void testCreatePet() {
        PetDTO dto = new PetDTO();
        dto.setName("tom");
        dto.setSpecies("cat");
        dto.setAge(5);
        dto.setOwnerName("jenny");

        Pet petToSave = new Pet();
        petToSave.setName("tom");
        petToSave.setSpecies("cat");
        petToSave.setAge(5);
        petToSave.setOwnerName("jenny");

        Pet savedPet = new Pet();
        savedPet.setId(1L);
        savedPet.setName("tom");
        savedPet.setSpecies("cat");
        savedPet.setAge(5);
        savedPet.setOwnerName("jenny");

        when(petRepository.save(any(Pet.class))).thenReturn(savedPet);

        PetDTO result = petService.createPet(dto);

        assertEquals(1L, result.getId());
        assertEquals("tom", result.getName());
        assertEquals("cat", result.getSpecies());
        assertEquals(5, result.getAge());
        assertEquals("jenny", result.getOwnerName());

        verify(petRepository).save(any(Pet.class));
    }

    @Test
    void testUpdatePet_Found() {
        Long id = 1L;

        Pet existingPet = new Pet();
        existingPet.setId(id);
        existingPet.setName("tom");
        existingPet.setSpecies("cat");
        existingPet.setAge(3);
        existingPet.setOwnerName("jenny");

        PetDTO updateDto = new PetDTO();
        updateDto.setId(id);
        updateDto.setName("robert");
        updateDto.setSpecies("dog");
        updateDto.setAge(4);
        updateDto.setOwnerName("bob");

        Pet updatedPet = new Pet();
        updatedPet.setId(id);
        updatedPet.setName("robert");
        updatedPet.setSpecies("dog");
        updatedPet.setAge(4);
        updatedPet.setOwnerName("bob");

        when(petRepository.findById(id)).thenReturn(Optional.of(existingPet));
        when(petRepository.save(any(Pet.class))).thenReturn(updatedPet);


        Optional<PetDTO> result = petService.updatePet(updateDto);

        assertTrue(result.isPresent());
        assertEquals("robert", result.get().getName());
        assertEquals("dog", result.get().getSpecies());
        assertEquals(4, result.get().getAge());
        assertEquals("bob", result.get().getOwnerName());

        verify(petRepository).findById(id);
        verify(petRepository).save(any(Pet.class));
    }

    @Test
    void testUpdatePet_NotFound() {
        Long id = 1L;
        PetDTO updateDto = new PetDTO();
        updateDto.setId(id);
        updateDto.setName("tom");

        when(petRepository.findById(id)).thenReturn(Optional.empty());

        Optional<PetDTO> result = petService.updatePet(updateDto);

        assertTrue(result.isEmpty());

        verify(petRepository).findById(id);
        verifyNoMoreInteractions(petRepository);
    }

    @Test
    void testDeletePet_Found() {
        Long id = 1L;

        Pet existingPet = new Pet();
        existingPet.setId(id);

        when(petRepository.findById(id)).thenReturn(Optional.of(existingPet));
        doNothing().when(petRepository).deleteById(id);

        boolean result = petService.deletePet(id);

        assertTrue(result);

        verify(petRepository).findById(id);
        verify(petRepository).deleteById(id);
    }

    @Test
    void testDeletePet_NotFound() {
        Long id = 1L;

        when(petRepository.findById(id)).thenReturn(Optional.empty());

        boolean result = petService.deletePet(id);

        assertFalse(result);

        verify(petRepository).findById(id);
        verify(petRepository, never()).deleteById(any());
    }
}
