package org.example.Libs;

import java.util.List;

public interface Searchable<SearchKey, Result> {
    List<Result> searchBy(SearchKey key);
}
