package unixfilesearch.search.predicates.impl;

import unixfilesearch.file.FileNode;
import unixfilesearch.search.predicates.CompositeFilePredicate;
import unixfilesearch.search.predicates.FilePredicate;

import java.util.List;

public class OrPredicate implements CompositeFilePredicate {

    private final List<FilePredicate> predicates;

    public OrPredicate(List<FilePredicate> predicates) {
        this.predicates = predicates;
    }

    @Override
    public boolean isMatch(FileNode fileNode) {
        return predicates.stream().anyMatch(predicate -> predicate.isMatch(fileNode));
    }

}

