package org.skypro.skyshop.search;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class SearchEngine {
    private final Set<Searchable> searchables = new HashSet<>();

    public SearchEngine() {
    }

    public void add(Searchable searchable) {
        searchables.add(searchable);
    }

    public Set<Searchable> search(String query) {
        String queryLower = query.toLowerCase();
        return searchables.stream()
                .filter(s -> s.getSearchTerm().toLowerCase().contains(queryLower))
                .collect(Collectors.toCollection(() -> new TreeSet<>(new SearchableComparator())));
    }


    public Searchable findBest(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestCount = 0;
        String queryLower = search.toLowerCase();

        for (Searchable searchable : searchables) {
            int count = countOccurrences(searchable.getSearchTerm().toLowerCase(), queryLower);
            if (count > bestCount) {
                best = searchable;
                bestCount = count;
            }
        }

        if (best == null) {
            throw new BestResultNotFound(search);
        }
        return best;
    }

    private int countOccurrences(String str, String substring) {
        int count = 0;
        int index = 0;
        int substringIndex = str.indexOf(substring, index);
        while (substringIndex != -1) {
            count++;
            index = substringIndex + substring.length();
            substringIndex = str.indexOf(substring, index);
        }
        return count;
    }
}
