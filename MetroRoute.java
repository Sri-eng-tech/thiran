import java.util.*;
public class MetroRoute {
    public static void main(String[] args) {

        String[] greenLine = {"A", "B", "C", "J", "K", "D", "E", "F", "G", "H"};
        
        String[] redLine = {"I", "C", "J", "K", "L", "D", "E", "F", "M", "N", "G", "H"};
       
        ArrayList<String> junctions = new ArrayList<>();
        for (String g : greenLine) {
            for (String r : redLine) {
                if (g.equals(r)) {
                    junctions.add(g);
                }
            }
        }

        System.out.println("Junction Stations: " + junctions);

        String start = "A";
        String destination = "E";

        int startIndex = Arrays.asList(greenLine).indexOf(start);
        int destIndex = Arrays.asList(greenLine).indexOf(destination);
        int count = 0;

        for (int i = startIndex; i <= destIndex; i++) {
            if (junctions.contains(greenLine[i])) {
                count++;
            }
        }
        System.out.println("Number of junctions Krish travels through to reach Varun: " + count);
    }
}