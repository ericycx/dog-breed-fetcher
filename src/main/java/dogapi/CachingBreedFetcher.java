package dogapi;

import java.util.*;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
public class CachingBreedFetcher implements BreedFetcher {
    // TODO Task 2: Complete this class
    private int callsMade = 0;
    private BreedFetcher breedFetcher;
    private Map<String,List<String>> cached;

    public CachingBreedFetcher(BreedFetcher fetcher) {
        this.breedFetcher = fetcher;
        this.cached = new HashMap<>();
    }
    @Override
    public List<String> getSubBreeds(String breed) {
        if (!cached.containsKey(breed)) {
            try {
                callsMade++;
                List<String> breeds = breedFetcher.getSubBreeds(breed);
                cached.put(breed, breeds);
                return breeds;
            } catch (BreedNotFoundException e) {
                throw e;
        }
        }else  {
            return cached.get(breed);
        }
    }

    public int getCallsMade() {
        return callsMade;
    }
}