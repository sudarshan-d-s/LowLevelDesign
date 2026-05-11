package unixfilesearch;

import unixfilesearch.file.DirectoryNode;
import unixfilesearch.file.FileNode;
import unixfilesearch.search.SearchCriteria;
import unixfilesearch.file.FileAttribute;

import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class FileSearch {

    public List<FileNode> search(FileNode fileNode, SearchCriteria searchCriteria){
        Deque<FileNode> queue = new ArrayDeque<>();
        List<FileNode> files = new ArrayList<>();

        queue.offer(fileNode);

        while(!queue.isEmpty()){
            FileNode file = queue.poll();

            if(searchCriteria.isMatch(file)){
                files.add(file);
            }

            Boolean isDirectory = (Boolean)file.extractAttribute(FileAttribute.IS_DIRECTORY);
            if(!isDirectory){
                continue;
            }

            for(FileNode curFile : ((DirectoryNode)file).getChildren()){
                queue.offer(curFile);
            }

        }

        return files;
    }

}
