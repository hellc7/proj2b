package ngrams;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import edu.princeton.cs.algs4.In;
import org.checkerframework.checker.units.qual.Time;

/**
 * An object that provides utility methods for making queries on the
 * Google NGrams dataset (or a subset thereof).
 *
 * An NGramMap stores pertinent data from a "words file" and a "counts
 * file". It is not a map in the strict sense, but it does provide additional
 * functionality.
 *
 * @author Josh Hug
 */
public class NGramMap {

    // TODO: Add any necessary static/instance variables.

    /**
     * Constructs an NGramMap from WORDSFILENAME and COUNTSFILENAME.
     */
    private Map<String,TimeSeries> words;
    private TimeSeries counts;
    public NGramMap(String wordsFilename, String countsFilename) {
        words=new HashMap<>();
        counts=new TimeSeries();
        In in_words=new In(wordsFilename);
        while(in_words.hasNextLine()){
            String nextLine=in_words.readLine();
            String[] splitLine=nextLine.split("\t");
            String name=splitLine[0];
            int key=Integer.parseInt(splitLine[1]);
            double value=Double.parseDouble(splitLine[2]);
            if(!words.containsKey(name))
                words.put(name,new TimeSeries());
            words.get(name).put(key,value);
        }
        In in_counts=new In(countsFilename);
        while(in_counts.hasNextLine()){
            String nextLine=in_counts.readLine();
            String[] splitLine=nextLine.split(",");
            int key=Integer.parseInt(splitLine[0]);
            double value=Double.parseDouble(splitLine[1]);
            counts.put(key,value);
        }
    }

    /**
     * Provides the history of WORD between STARTYEAR and ENDYEAR, inclusive of both ends. The
     * returned TimeSeries should be a copy, not a link to this NGramMap's TimeSeries. In other
     * words, changes made to the object returned by this function should not also affect the
     * NGramMap. This is also known as a "defensive copy". If the word is not in the data files,
     * returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word, int startYear, int endYear) {
        if(!words.containsKey(word))
            return new TimeSeries();
        return new TimeSeries(words.get(word),startYear,endYear);
    }

    /**
     * Provides the history of WORD. The returned TimeSeries should be a copy, not a link to this
     * NGramMap's TimeSeries. In other words, changes made to the object returned by this function
     * should not also affect the NGramMap. This is also known as a "defensive copy". If the word
     * is not in the data files, returns an empty TimeSeries.
     */
    public TimeSeries countHistory(String word) {
        return countHistory(word,TimeSeries.MIN_YEAR,TimeSeries.MAX_YEAR);
    }

    /**
     * Returns a defensive copy of the total number of words recorded per year in all volumes.
     */
    public TimeSeries totalCountHistory() {
        return new TimeSeries(counts,TimeSeries.MIN_YEAR,TimeSeries.MAX_YEAR);
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD between STARTYEAR
     * and ENDYEAR, inclusive of both ends. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word, int startYear, int endYear) {
        if(!words.containsKey(word))
            return new TimeSeries();
        return (new TimeSeries(words.get(word),startYear,endYear)).dividedBy(counts);
    }

    /**
     * Provides a TimeSeries containing the relative frequency per year of WORD compared to all
     * words recorded in that year. If the word is not in the data files, returns an empty
     * TimeSeries.
     */
    public TimeSeries weightHistory(String word) {
        return weightHistory(word,TimeSeries.MIN_YEAR,TimeSeries.MAX_YEAR);
    }

    /**
     * Provides the summed relative frequency per year of all words in WORDS between STARTYEAR and
     * ENDYEAR, inclusive of both ends. If a word does not exist in this time frame, ignore it
     * rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words,
                                          int startYear, int endYear) {
        TimeSeries ret=new TimeSeries();
        for(String word:words)
            ret=ret.plus((new TimeSeries(this.words.get(word),startYear,endYear)));
        return ret.dividedBy(counts);
    }

    /**
     * Returns the summed relative frequency per year of all words in WORDS. If a word does not
     * exist in this time frame, ignore it rather than throwing an exception.
     */
    public TimeSeries summedWeightHistory(Collection<String> words) {
        return summedWeightHistory(words,TimeSeries.MIN_YEAR,TimeSeries.MAX_YEAR);
    }
}
