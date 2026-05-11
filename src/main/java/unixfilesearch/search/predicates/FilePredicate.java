package unixfilesearch.search.predicates;

import unixfilesearch.file.FileNode;

public interface FilePredicate {

    boolean isMatch(FileNode fileNode);
}
