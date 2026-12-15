package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;

import java.util.*;

public class HyponymsHandler extends NgordnetQueryHandler {
    private HyponymsGraph hg;
    private NGramMap ngm;

    public HyponymsHandler(NGramMap ngm,HyponymsGraph hg){
        this.hg=hg;
        this.ngm=ngm;
    }

    @Override
    public String handle(NgordnetQuery q){
        Set<String> tmp=new HashSet<>(hg.queryWord(q.words().get(0)));
        for(int i=1;i<q.words().size();i++)
            tmp.retainAll(new HashSet<>(hg.queryWord(q.words().get(i))));
        List<String> ret=new ArrayList<>(tmp);
        if(q.k()!=0){
            ret.sort((a,b)->Double.compare(
                    ngm.countHistory(b,q.startYear(),q.endYear()).values().stream().mapToDouble(v->v).sum(),
                    ngm.countHistory(a,q.startYear(),q.endYear()).values().stream().mapToDouble(v->v).sum()
            ));
            int last=ret.size();
            while(last>0){
                last--;
                if(ngm.countHistory(ret.get(last),q.startYear(),q.endYear()).values().stream().mapToDouble(v->v).sum()>0)
                    break;
            }
            last=(q.k()<last?q.k():last);
            ret=ret.subList(0,last);
        }
        ret.sort(String::compareTo);
        return String.join(", ",ret);
    }
}
