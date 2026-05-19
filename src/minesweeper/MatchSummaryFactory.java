package minesweeper;

import java.util.*;

import java.io.*;
import java.nio.file.*;

public class MatchSummaryFactory {
	
	public static  MatchDataset readMatches(String filename) {

	    List<MatchSummary> res = new ArrayList<>();

	    try {

	        List<String> lines = Files.readAllLines(Paths.get(filename));
	        lines.remove(0);

	        for (String line : lines) {

	            MatchSummary m = parseMatch(line);

	            res.add(m);
	        }

	    } catch (IOException e) {

	        e.printStackTrace();
	    }

	    return new MatchDataset (new TreeSet<>(res));
	}
	
	public static MatchSummary parseMatch (String line) {
		String [] division = line.split(",");
		int matchId = Integer.valueOf(division[0].trim());
		String botType = division[1].trim();
		String result = division[2].trim();
		Long timeMs = Long.valueOf(division[3].trim());
		int totalClicks = Integer.valueOf(division[4].trim());
		return new MatchSummary (matchId, botType, result, timeMs, totalClicks);
	}

}
