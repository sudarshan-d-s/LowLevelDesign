package unixfilesearch;

import unixfilesearch.file.DirectoryNode;
import unixfilesearch.file.FileNode;
import unixfilesearch.file.FileNodeType;
import unixfilesearch.search.SearchCriteria;

import java.util.ArrayList;
import java.util.List;

public class FileSearch {

    public List<FileNode> search(FileNode fileNode, SearchCriteria searchCriteria){
        List<FileNode> files = new ArrayList<>();
        searchHelper(fileNode, searchCriteria, files);
        return files;
    }

    private void searchHelper(FileNode fileNode, SearchCriteria searchCriteria, List<FileNode> files){
        if(null == fileNode){
          return;
        }

        if(searchCriteria.isMatch(fileNode)){
            files.add(fileNode);
        }

        if(fileNode.getFileType() == FileNodeType.DIRECTORY){
            for(FileNode file : ((DirectoryNode)fileNode).getChildren()){
                searchHelper(file, searchCriteria, files);
            }
        }

    }

}
