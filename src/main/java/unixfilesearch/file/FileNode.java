package unixfilesearch.file;

public abstract class FileNode {

    private final String name;
    private final long size;
    private final String owner;

    public FileNode(String name, long size, String owner) {
        this.name = name;
        this.size = size;
        this.owner = owner;
    }

    public abstract FileNodeType getFileType();

    public String getName() {
        return name;
    }

    public long getSize() {
        return size;
    }

    public String getOwner() {
        return owner;
    }

}
