package unixfilesearch;

import java.util.List;

public class RegularFile extends File {

    public RegularFile(String name, long size, String owner, FileType fileType) {
        super(name, size, owner, fileType);
    }

}
