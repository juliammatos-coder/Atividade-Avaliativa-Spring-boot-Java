package com.julia.br.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.julia.br.Entities.Animal;

public interface Animalrepository extends JpaRepository<Animal, Long> {

}
