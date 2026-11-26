package com.julia.br.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.julia.br.Entities.Animal;
import com.julia.br.Service.AnimalService;

@RestController
@RequestMapping("/animal")
public class AnimalController {
		
		private static com.julia.br.Entities.Animal Animal = null;
		private final AnimalService animalservice;
		
		public AnimalController(AnimalService animalservice){
	        this .animalservice= animalservice;
	}
		@GetMapping("/{id}")
		public ResponseEntity<com.julia.br.Entities.Animal> getAnimal (@PathVariable Long id){
			Animal = animalservice.getAnimalByid(id);
			if(Animal !=null) {
				return ResponseEntity.ok(Animal);
			}else {
				return ResponseEntity.notFound().build();
			}
				}
		    @GetMapping
		    public List<Animal> getAllJogos(){
		    	return animalservice.getTodosAnimal();
		    }
		    @PostMapping("/create")
		    public Animal createJogo(@RequestParam("name")String name,
		    		@RequestParam("tipo")String tipo,
		    		@RequestParam("raça") String raça, 
		    		@RequestParam("idade") int idade,
		    		@RequestParam("sexo") char sexo,
		    		@RequestParam("tutorNome") String tutorNome,
		    		@RequestParam("thumbnail") MultipartFile thumbnaill) throws IOException{
		    	byte []imageBytes= thumbnaill.getBytes();
		    	Animal animal= new Animal();
		    	animal.setName(name);
		    	animal.setRaça(raça);
		    	animal.setIdade(idade);
		    	animal.setSexo(sexo);
		    	animal.setTutorNome(tutorNome);
		    	animal.setThumbnail(imageBytes);
		    	
		    	return animalservice.salvarAnimal(animal);
		    	
		    }
		    		 {
		    	
		    }
}
