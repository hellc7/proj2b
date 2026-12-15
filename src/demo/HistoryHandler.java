package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import net.sf.saxon.regex.History;
import ngrams.NGramMap;
import ngrams.TimeSeries;
import plotting.Plotter;
import org.knowm.xchart.XYChart;

import java.util.List;
import java.util.ArrayList;


public class HistoryHandler extends NgordnetQueryHandler {
    private NGramMap ngm;

    @Override
    public String handle(NgordnetQuery q) {
        System.out.println("Got query that looks like:");
        System.out.println("Words: " + q.words());
        System.out.println("Start Year: " + q.startYear());
        System.out.println("End Year: " + q.endYear());

        List<TimeSeries> ts=new ArrayList<TimeSeries>();
        for(int i=0;i<q.words().size();i++)
            ts.add(ngm.weightHistory(q.words().get(i),q.startYear(),q.endYear()));

        XYChart chart = Plotter.generateTimeSeriesChart(q.words(),ts);
        String encodedImage = Plotter.encodeChartAsString(chart);

        return encodedImage;
    }

    public HistoryHandler(NGramMap map){
        ngm=map;
    }
}
