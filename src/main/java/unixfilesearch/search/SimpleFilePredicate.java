package unixfilesearch.search;

import unixfilesearch.file.FileNode;

public interface SimpleFilePredicate extends FilePredicate{
    public boolean isMatch(FileNode fileNode);
}
