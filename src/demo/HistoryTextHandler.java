package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;

import java.util.List;

public class HistoryTextHandler extends NgordnetQueryHandler {
    private NGramMap ngm;
    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        int startYear = q.startYear();
        int endYear = q.endYear();

        String response="";
        for(String i:words)
            response+=i+": "+ngm.weightHistory(i,startYear,endYear).toString()+'\n';

        return response;
    }

    public HistoryTextHandler(NGramMap map){
        ngm=map;
    }
}
