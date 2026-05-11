package unixfilesearch.search.predicates.impl;

import unixfilesearch.file.FileNode;
import unixfilesearch.search.predicates.CompositeFilePredicate;
import unixfilesearch.search.predicates.FilePredicate;

import java.util.List;

public class AndPredicate implements CompositeFilePredicate {

    private final List<FilePredicate> predicates;

    public AndPredicate(List<FilePredicate> predicates) {
        this.predicates = predicates;
    }

    @Override
    public boolean isMatch(FileNode fileNode) {
        return predicates.stream().allMatch(predicate -> predicate.isMatch(fileNode));
    }

}
