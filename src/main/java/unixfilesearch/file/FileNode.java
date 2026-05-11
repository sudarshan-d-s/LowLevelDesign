package unixfilesearch.file;

public abstract class FileNode {

    private final String name;
    private final long size;
    private final String owner;
    private final boolean isDirectory;

    public FileNode(String name, long size, String owner, boolean isDirectory) {
        this.name = name;
        this.size = size;
        this.owner = owner;
        this.isDirectory = isDirectory;
    }

    public Object extractAttribute(FileAttribute fileAttribute){

        return switch(fileAttribute){
            case FileAttribute.NAME -> this.name;
            case FileAttribute.SIZE -> this.size;
            case FileAttribute.OWNER -> this.owner;
            case FileAttribute.IS_DIRECTORY -> this.isDirectory;
        };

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
