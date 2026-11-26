package com.julia.br.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.julia.br.Entities.Animal;
import com.julia.br.Repository.Animalrepository;
@Service
public class AnimalService {
	private final Animalrepository animalRepository;

	public AnimalService(Animalrepository animalRepository) {
		this.animalRepository = animalRepository;
	}

	public Animal getAnimalByid(Long id) {
		return animalRepository.findById(id).orElse(null);
	}

	public List<Animal> getTodosAnimal() {
		return animalRepository.findAll();
	}

	public Animal salvarAnimal(Animal animal) {
		return animalRepository.save(animal);
	}

	public void deleteAnimal(Long id) {
		animalRepository.deleteById(id);
	}
}
