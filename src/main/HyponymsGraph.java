package main;

import edu.princeton.cs.algs4.In;

import java.util.*;

public class HyponymsGraph{
    DiGraph dg;
    List<List<String>> value;
    Map<String,List<Integer> > pos;

    public HyponymsGraph(String synsets,String hyponyms){
        dg=new DiGraph();
        value=new ArrayList<>();
        pos=new HashMap<>();

        In in_synsets=new In(synsets);
        while(in_synsets.hasNextLine()){
            String nextLine=in_synsets.readLine();
            String[] splitLine=nextLine.split(",");
            dg.addNode();
            int id=Integer.parseInt(splitLine[0]);
            List<String> v=new ArrayList<>(Arrays.asList(splitLine[1].split(" ")));
            value.add(v);
            for(String s:v){
                if(!pos.containsKey(s))
                    pos.put(s,new ArrayList<>());
                pos.get(s).add(id);
            }
        }

        In in_hyponyms=new In(hyponyms);
        while(in_hyponyms.hasNextLine()){
            String nextLine=in_hyponyms.readLine();
            String[] splitLine=nextLine.split(",");
            for(int i=1;i<splitLine.length;i++)
                dg.addEdge(Integer.parseInt(splitLine[0]),Integer.parseInt(splitLine[i]));
        }
    }

    public List<String> queryWord(String word){
        Set<Integer> tmp=new HashSet<>();
        for(int i:pos.get(word))
            tmp.addAll(dg.reachableNode(i));
        Set<String> ret=new TreeSet<>();
        for(int i:tmp)
            ret.addAll(value.get(i));
        return new ArrayList<>(ret);
    }
}
