package unixfilesearch.search.operators.impl;

import unixfilesearch.search.operators.CompareOperator;

import java.util.Objects;

public class EqualsOperator<T> implements CompareOperator<T> {
    @Override
    public boolean isMatch(T attributeValue, T expectedValue) {
        return Objects.equals(attributeValue, expectedValue);
    }
}
