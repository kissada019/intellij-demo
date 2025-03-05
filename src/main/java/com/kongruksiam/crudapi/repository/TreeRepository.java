package com.kongruksiam.crudapi.repository;

import com.kongruksiam.crudapi.entity.tree.Tree;
import com.kongruksiam.crudapi.entity.tree.TreeDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TreeRepository extends JpaRepository<Tree, Integer> {
    @Query(value = "SELECT sum(price_old) as sum FROM tree", nativeQuery = true)
    Double findSumPrice();

    @Query(value = "SELECT count(*) FROM tree", nativeQuery = true)
    long countByStatus();

    @Query(value = "SELECT id, name, amount, price_old, price_new, species, status FROM tree", nativeQuery = true)
    List<Tree> findByStatus();

}
