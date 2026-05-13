package unixfilesearch.file;

public interface FileAttributeExtractor<T>{

    T extractFileAttribute(FileNode fileNode);

}
