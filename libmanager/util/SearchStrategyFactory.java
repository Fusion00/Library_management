package com.airtribe.libmanager.util;

import com.airtribe.libmanager.constants.AppConstants;
import com.airtribe.libmanager.interfaces.SearchStrategy;

public class SearchStrategyFactory {
    public static SearchStrategy getStrategy(String type) {
        switch (type.toLowerCase()) {
            case AppConstants.SEARCH_TYPE_TITLE: return new TitleSearchStrategy();
            case AppConstants.SEARCH_TYPE_AUTHOR: return new AuthorSearchStrategy();
            default: throw new IllegalArgumentException("Unknown search strategy: " + type);
        }
    }
}