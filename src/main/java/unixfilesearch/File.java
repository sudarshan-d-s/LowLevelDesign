package unixfilesearch;

public abstract class File {

    private final String name;
    private final long size;
    private final String owner;
    private final FileType fileType;

    public File(String name, long size, String owner, FileType fileType) {
        this.name = name;
        this.size = size;
        this.owner = owner;
        this.fileType = fileType;
    }

    public FileType getFileType() {
        return fileType;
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

}
