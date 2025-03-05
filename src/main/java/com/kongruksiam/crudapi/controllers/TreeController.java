package com.kongruksiam.crudapi.controllers;

import com.kongruksiam.crudapi.entity.tree.Tree;
import com.kongruksiam.crudapi.entity.tree.TreeDTO;
import com.kongruksiam.crudapi.entity.user.User;
import com.kongruksiam.crudapi.services.TreeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("http://localhost:3000")
@RequestMapping("/api")
public class TreeController {

    private TreeService treeService;

    public TreeController(TreeService treeService) {
        this.treeService = treeService;
    }

    @PostMapping("/trees")
    public Tree addTree(@RequestBody Tree tree){
        tree.setId(0);
        return treeService.save(tree);
    }

    @GetMapping("/trees")
    public List<Tree> getAllUser(){
        return treeService.findAll();
    }

    @GetMapping("/trees/{id}")
    public Tree getTree(@PathVariable int id){
        Tree myTree = treeService.findById(id);
        if(myTree==null){
            throw  new RuntimeException("ไม่พบข้อมูลต้นไม้รหัส"+id);
        }
        return myTree;
    }

    @PutMapping("/trees")
    public Tree updateTree(@RequestBody Tree tree){
        return treeService.save(tree);
    }


    @DeleteMapping("/trees/{id}")
    public String deleteTree(@PathVariable int id){
        Tree myUser = treeService.findById(id);
        if(myUser==null){
            throw  new RuntimeException("ไม่พบข้อมูลผู้ใช้รหัส"+id);
        }
        treeService.deleteById(id);
        return "ลบข้อมูลผู้ใช้รหัส" + id + "เรัยบร้อยแล้ว";
    }

    @GetMapping("/trees/sum")
    public Double findSumPrice() {
        return treeService.findSumPrice();
    }

    @GetMapping("/trees/status")
    public Map<String, Object> getTreeAndCountByStatus(){
        long count = treeService.countByStatus();
        List<Tree> trees = treeService.findByStatus();

        return Map.of("count",count,"trees",trees);

    }

    @GetMapping("/trees/checkstatus")
    public ResponseEntity<TreeDTO> getCheckStatus(){
        long count = treeService.countByStatus();
        List<Tree> trees = treeService.findByStatus();

        TreeDTO response = new TreeDTO(count, trees);

        return ResponseEntity.ok(response);

    }
}
