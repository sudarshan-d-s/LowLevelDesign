package unixfilesearch.search.predicates.impl;

import unixfilesearch.file.FileNode;
import unixfilesearch.search.predicates.CompositeFilePredicate;
import unixfilesearch.search.predicates.FilePredicate;


public class NotPredicate implements CompositeFilePredicate {

    private final FilePredicate predicate;

    public NotPredicate(FilePredicate predicate) {
        this.predicate = predicate;
    }

    @Override
    public boolean isMatch(FileNode fileNode) {
        return !predicate.isMatch(fileNode);
    }
}
