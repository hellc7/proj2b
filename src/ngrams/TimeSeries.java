package ngrams;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/**
 * An object for mapping a year number (e.g. 1996) to numerical data. Provides
 * utility methods useful for data analysis.
 *
 * @author Josh Hug
 */
public class TimeSeries extends TreeMap<Integer, Double> {

    /** If it helps speed up your code, you can assume year arguments to your NGramMap
     * are between 1400 and 2100. We've stored these values as the constants
     * MIN_YEAR and MAX_YEAR here. */
    public static final int MIN_YEAR = 1400;
    public static final int MAX_YEAR = 2100;

    /**
     * Constructs a new empty TimeSeries.
     */
    public TimeSeries() {
        super();
    }

    /**
     * Creates a copy of TS, but only between STARTYEAR and ENDYEAR,
     * inclusive of both end points.
     */
    public TimeSeries(TimeSeries ts, int startYear, int endYear) {
        for(int i=startYear;i<=endYear;i++){
            Double v=ts.get(i);
            if(v!=null)
                put(i,v);
        }
    }

    /**
     *  Returns all years for this time series in ascending order.
     */
    public List<Integer> years() {
        List<Integer> ret=new ArrayList<Integer>();
        for(int i=MIN_YEAR;i<=MAX_YEAR;i++){
            Double v=get(i);
            if(v!=null)
                ret.add(i);
        }
        return ret;
    }

    /**
     *  Returns all data for this time series. Must correspond to the
     *  order of years().
     */
    public List<Double> data() {
        List<Integer> y=years();
        List<Double> ret=new ArrayList<Double>();
        for(int i:y)
            ret.add(get(i));
        return ret;
    }

    /**
     * Returns the year-wise sum of this TimeSeries with the given TS. In other words, for
     * each year, sum the data from this TimeSeries with the data from TS. Should return a
     * new TimeSeries (does not modify this TimeSeries).
     *
     * If both TimeSeries don't contain any years, return an empty TimeSeries.
     * If one TimeSeries contains a year that the other one doesn't, the returned TimeSeries
     * should store the value from the TimeSeries that contains that year.
     */
    public TimeSeries plus(TimeSeries ts) {
        TimeSeries ret=new TimeSeries();
        for(int i=MIN_YEAR;i<=MAX_YEAR;i++){
            Double v1=get(i),v2=ts.get(i);
            if(v1!=null||v2!=null)
                ret.put(i,(v1==null?0:v1)+(v2==null?0:v2));
        }
        return ret;
    }

    /**
     * Returns the quotient of the value for each year this TimeSeries divided by the
     * value for the same year in TS. Should return a new TimeSeries (does not modify this
     * TimeSeries).
     *
     * If TS is missing a year that exists in this TimeSeries, throw an
     * IllegalArgumentException.
     * If TS has a year that is not in this TimeSeries, ignore it.
     */
    public TimeSeries dividedBy(TimeSeries ts) {
        TimeSeries ret=new TimeSeries();
        for(int i:years()){
            Double v1=get(i),v2=ts.get(i);
            if(v2==null)
                throw new IllegalArgumentException("dividedBy Error");
            if(v1!=null)
                ret.put(i,v1/v2);
        }
        return ret;
    }
}
