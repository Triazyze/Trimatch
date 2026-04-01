package fr.trimatch.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.trimatch.backend.model.skins.GemSkinSet;

import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/* Chargement des skins et de leur shapes dans une même requête, en excluant les doublons
Evite le lazy loading et necessite l'utilisation de Set ET List*/
public interface GemSkinSetRepository extends JpaRepository<GemSkinSet, Integer> {

    @Query("""
        select distinct gss
        from GemSkinSet gss
        join fetch gss.gemSkins gs
        left join fetch gs.shapes
        where gss.id = :id
    """)
    Optional<GemSkinSet> findByIdWithSkinsAndShapes(@Param("id") int id);
}

