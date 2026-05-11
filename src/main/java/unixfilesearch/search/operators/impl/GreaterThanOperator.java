package unixfilesearch.search.operators.impl;

import unixfilesearch.search.operators.CompareOperator;

public class GreaterThanOperator<T extends Number> implements CompareOperator<T> {
    @Override
    public boolean isMatch(T attributeValue, T expectedValue) {
        return Double.compare(attributeValue.doubleValue(), expectedValue.doubleValue()) > 0;
    }
}

