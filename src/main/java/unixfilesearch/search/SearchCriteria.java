package unixfilesearch.search;

import unixfilesearch.file.FileNode;
import unixfilesearch.search.predicates.FilePredicate;

public class SearchCriteria {

    private final FilePredicate filePredicate;

    public SearchCriteria(FilePredicate filePredicate) {
        this.filePredicate = filePredicate;
    }

    public boolean isMatch(FileNode fileNode){
        return this.filePredicate.isMatch(fileNode);
    }
}
