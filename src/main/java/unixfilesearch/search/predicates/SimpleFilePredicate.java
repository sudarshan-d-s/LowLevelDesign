package unixfilesearch.search.predicates;

import unixfilesearch.file.FileAttribute;
import unixfilesearch.file.FileNode;
import unixfilesearch.search.operators.CompareOperator;

public class SimpleFilePredicate<T> implements FilePredicate {

    private final FileAttribute fileAttribute;
    private final T expectedValue;
    private final CompareOperator<T> compareOperator;

    public SimpleFilePredicate(FileAttribute fileAttribute, T expectedValue, CompareOperator<T> compareOperator) {
        this.fileAttribute = fileAttribute;
        this.expectedValue = expectedValue;
        this.compareOperator = compareOperator;
    }

    @Override
    public boolean isMatch(FileNode fileNode) {
        Object attributeValue = fileNode.extractAttribute(fileAttribute);
        if(expectedValue.getClass().isInstance(attributeValue)){
            return compareOperator.isMatch((T)attributeValue, expectedValue);
        }
        return false;
    }
}


