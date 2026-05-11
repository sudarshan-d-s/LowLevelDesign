package unixfilesearch.search.operators;

public interface CompareOperator<T> {

    boolean isMatch(T attributeValue, T expectedValue);

}
