import java.util.*;

class RailwayGraph {

    HashMap<String, ArrayList<String>> graph =
    new HashMap<>();


    // Add station

    void addStation(String station) {

        graph.putIfAbsent(
        station,
        new ArrayList<>());
    }



    // Add direct train connection

    void addEdge(String a, String b) {

        addStation(a);
        addStation(b);

        graph.get(a).add(b);
        graph.get(b).add(a);
    }




    // BFS shortest path

    void shortestPath(String start,
                      String end) {


        Queue<String> queue =
        new LinkedList<>();


        HashMap<String,String> parent =
        new HashMap<>();


        HashMap<String,Integer> distance =
        new HashMap<>();


        queue.add(start);

        distance.put(start,0);

        parent.put(start,null);



        while(!queue.isEmpty()) {


            String current =
            queue.poll();


            if(current.equals(end))
                break;


            for(String next :
                graph.get(current)) {


                if(!distance.containsKey(next)) {


                    distance.put(next,
                    distance.get(current)+1);


                    parent.put(next,current);


                    queue.add(next);
                }
            }
        }



        System.out.println(
        "Minimum Hops = "
        +distance.get(end));


        ArrayList<String> path =
        new ArrayList<>();


        String temp=end;


        while(temp!=null) {

            path.add(temp);

            temp=parent.get(temp);
        }


        Collections.reverse(path);


        System.out.println(
        "Route : "+path);
    }




    // Traversal

    void traversal() {


        for(String s:graph.keySet()) {


            System.out.println(
            s+" -> "+graph.get(s));
        }
    }
}




public class Main {


    public static void main(String args[]) {


        RailwayGraph rail =
        new RailwayGraph();


        rail.addEdge("SBC","MAS");
        rail.addEdge("SBC","HYD");
        rail.addEdge("SBC","CSTM");

        rail.addEdge("MAS","HWH");

        rail.addEdge("HWH","PNBE");

        rail.addEdge("HYD","BPL");

        rail.addEdge("BPL","NDLS");

        rail.addEdge("NDLS","PNBE");

        rail.addEdge("CSTM","NDLS");

        rail.addEdge("CSTM","BPL");

        rail.addEdge("HYD","MAS");



        System.out.println(
        "Railway Network:");

        rail.traversal();



        System.out.println(
        "\nSBC to PNBE Shortest Route:");

        rail.shortestPath(
        "SBC","PNBE");
    }
}
