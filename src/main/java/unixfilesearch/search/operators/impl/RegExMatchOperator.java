package unixfilesearch.search.operators.impl;

import unixfilesearch.search.operators.CompareOperator;

import java.util.regex.Pattern;

public class RegExMatchOperator<T extends String> implements CompareOperator<T> {
    @Override
    public boolean isMatch(T attributeValue, T expectedValue) {
        return Pattern.compile(expectedValue).matcher(attributeValue).matches();
    }
}
