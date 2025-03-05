package com.kongruksiam.crudapi.entity.tree;

import java.util.List;

public class TreeDTO {
    private long count;
    private List<Tree> tree;

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public List<Tree> getTree() {
        return tree;
    }

    public void setTree(List<Tree> tree) {
        this.tree = tree;
    }

    public TreeDTO(long count, List<Tree> tree) {
        this.count = count;
        this.tree = tree;
    }
}
