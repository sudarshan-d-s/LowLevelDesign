package unixfilesearch.file;

public class RegularFileNode extends FileNode {

    public RegularFileNode(String name, long size, String owner) {
        super(name, size, owner, false);
    }

}
