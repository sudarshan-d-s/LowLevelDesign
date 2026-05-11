package unixfilesearch.search;

import unixfilesearch.file.FileNode;

public interface FilePredicate {

    boolean isMatch(FileNode fileNode);
}
