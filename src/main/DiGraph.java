package main;

import org.checkerframework.checker.units.qual.A;

import java.util.List;
import java.util.ArrayList;

public class DiGraph{
    List<List<Integer> > neighbour;
    public DiGraph(){
        neighbour=new ArrayList<List<Integer> >();
    }
    public DiGraph(int nodeNum){
        neighbour=new ArrayList<>();
        for(int i=0;i<nodeNum;i++)
            addNode();
    }
    public void addNode(){
        neighbour.add(new ArrayList<Integer>());
    }
    public void addEdge(int start,int end){
        neighbour.get(start).add(end);
    }
    public List<Integer> reachableNode(int start){
        List<Integer> ret=new ArrayList<>();
        ret.add(start);
        boolean[] flag=new boolean[neighbour.size()];
        flag[start]=true;
        int i=0;
        while(i<ret.size()){
            int node=ret.get(i);
            for(int j:neighbour.get(node)){
                if(flag[j])
                    continue;
                flag[j]=true;
                ret.add(j);
            }
            i++;
        }
        return ret;
    }
}
