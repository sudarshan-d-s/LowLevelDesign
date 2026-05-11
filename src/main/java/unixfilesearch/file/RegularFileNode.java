package unixfilesearch.file;

public class RegularFileNode extends FileNode {

    public RegularFileNode(String name, long size, String owner, FileNodeType fileNodeType) {
        super(name, size, owner);
    }

    @Override
    public FileNodeType getFileType() {
        return FileNodeType.REGULAR_FILE;
    }

}
