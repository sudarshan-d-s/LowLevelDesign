package unixfilesearch.search.predicates;

import unixfilesearch.file.FileNode;
import unixfilesearch.file.FileAttributeExtractor;
import unixfilesearch.search.operators.CompareOperator;

public class SimpleFilePredicate<T> implements FilePredicate {

    private final FileAttributeExtractor<T> fileAttributeExtractor;
    private final T expectedValue;
    private final CompareOperator<T> compareOperator;

    public SimpleFilePredicate(FileAttributeExtractor<T> fileAttributeExtractor, T expectedValue,
                               CompareOperator<T> compareOperator) {
        this.fileAttributeExtractor = fileAttributeExtractor;
        this.expectedValue = expectedValue;
        this.compareOperator = compareOperator;
    }

    @Override
    public boolean isMatch(FileNode fileNode) {
        T attributeValue = fileAttributeExtractor.extractFileAttribute(fileNode);
        if(expectedValue.getClass().isInstance(attributeValue)){
            return compareOperator.isMatch(attributeValue, expectedValue);
        }
        return false;
    }
}


