package unixfilesearch.file;

import java.util.ArrayList;
import java.util.List;

public class DirectoryNode extends FileNode {

    private final List<FileNode> children;

    public DirectoryNode(String name, long size, String owner) {
        super(name, size, owner);
        children = new ArrayList<>();
    }

    @Override
    public FileNodeType getFileType() {
        return FileNodeType.DIRECTORY;
    }

    public void addFile(FileNode fileNode){
        children.add(fileNode);
    }

    public List<FileNode> getChildren(){
        return this.children;
    }
}
