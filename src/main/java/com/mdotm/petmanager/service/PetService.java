package com.mdotm.petmanager.service;

import com.mdotm.petmanager.dto.PetDTO;
import com.mdotm.petmanager.entity.Pet;
import com.mdotm.petmanager.mapper.PetMapper;
import com.mdotm.petmanager.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private PetMapper petMapper;

    public List<PetDTO> getAllPets() {
        List<Pet> pets = petRepository.findAll();
        return pets.stream()
                .map(petMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<PetDTO> getPetById(Long id) {
        return petRepository.findById(id).map(petMapper::toDTO);
    }

    public PetDTO createPet(PetDTO petDto) {
        Pet pet = petRepository.save(petMapper.toEntity(petDto));
        return petMapper.toDTO(pet);
    }

    public Optional<PetDTO> updatePet(PetDTO petDto) {
        Optional<Pet> existingPet = petRepository.findById(petDto.getId());
        if (existingPet.isEmpty()) {
            return Optional.empty();
        }

        Pet pet = petRepository.save(petMapper.toEntity(petDto));
        return Optional.of(petMapper.toDTO(pet));
    }

    public boolean deletePet(Long id) {
        Optional<Pet> existingPet = petRepository.findById(id);
        if (existingPet.isEmpty()) {
            return false;
        }

        petRepository.deleteById(id);
        return true;
    }
}
