package main;

import browser.NgordnetQueryHandler;
import ngrams.NGramMap;


public class AutograderBuddy {
    /** Returns a HyponymHandler */
    public static NgordnetQueryHandler getHyponymsHandler(
            String wordFile, String countFile,
            String synsetFile, String hyponymFile) {
        return new HyponymsHandler(new NGramMap(wordFile,countFile),new HyponymsGraph(synsetFile,hyponymFile));
        //throw new RuntimeException("Please fill out AutograderBuddy.java!");
    }
}
