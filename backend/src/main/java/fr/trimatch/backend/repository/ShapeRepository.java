package fr.trimatch.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.trimatch.backend.model.basicShapes.*;


// Un repository permet d'obtenir les methodes: findAll(), findById(id), save(entity), deleteById(id)
public interface ShapeRepository extends JpaRepository<Shape, Integer> {
    
}
