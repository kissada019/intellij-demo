package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.tree.Tree;
import com.kongruksiam.crudapi.entity.tree.TreeDTO;

import java.util.List;

public interface TreeService {
    Tree save(Tree tree);
    List<Tree> findAll();
    Tree findById(Integer id);
    void deleteById(Integer id);
    Double findSumPrice();
    long countByStatus();
    List<Tree> findByStatus();

}
