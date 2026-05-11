package unixfilesearch;

import java.util.ArrayList;
import java.util.List;

public class Directory extends File {

    private final List<File> children;

    public Directory(String name, long size, String owner, FileType fileType) {
        super(name, size, owner, fileType);
        children = new ArrayList<>();
    }

    void addFile(File file){
        children.add(file);
    }

    List<File> getChildren(){
        return this.children;
    }
}
