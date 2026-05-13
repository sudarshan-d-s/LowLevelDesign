package unixfilesearch.file;

public abstract class FileNode {

    private final String name;
    private final long size;
    private final String owner;
    private final Boolean isDirectory;

    public FileNode(String name, long size, String owner, Boolean isDirectory) {
        this.name = name;
        this.size = size;
        this.owner = owner;
        this.isDirectory = isDirectory;
    }

    public String getName() {
        return name;
    }

    public long getSize() {
        return size;
    }

    public String getOwner() {
        return owner;
    }

    public Boolean isDirectory() {
        return isDirectory;
    }

    @Override
    public String toString() {
        return "FileNode{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", owner='" + owner + '\'' +
                ", isDirectory=" + isDirectory +
                '}';
    }
}
