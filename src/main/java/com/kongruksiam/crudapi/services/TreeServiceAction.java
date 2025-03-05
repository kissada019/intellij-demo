package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.tree.Tree;
import com.kongruksiam.crudapi.entity.tree.TreeDTO;
import com.kongruksiam.crudapi.entity.user.UserDTO;
import com.kongruksiam.crudapi.repository.TreeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TreeServiceAction implements TreeService{

    private TreeRepository treeRepository;

    @Autowired
    public TreeServiceAction(TreeRepository treeRepository){this.treeRepository = treeRepository;}

    @Override
    public Tree save(Tree tree) {
        return treeRepository.save(tree);
    }

    @Override
    public List<Tree> findAll() {
        return treeRepository.findAll();
    }

    @Override
    public Tree findById(Integer id) {
        Optional<Tree> result = treeRepository.findById(id);
        Tree data = null;
        if(result.isPresent()){
            data=result.get();
        }else {
            throw  new RuntimeException("ไม่พบข้อมูลผู้ใช้รหัส"+id);
        }
        return data;
    }

    @Override
    public void deleteById(Integer id) {
        treeRepository.deleteById(id);
    }

    @Override
    public Double findSumPrice() {
        return treeRepository.findSumPrice();
    }

    @Override
    public long countByStatus() {
        return treeRepository.countByStatus();
    }

    @Override
    public List<Tree> findByStatus() {
        return treeRepository.findByStatus();
    }
}
