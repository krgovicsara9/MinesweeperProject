package minesweeper;

import java.util.*;

public class MatchDataset {
	private SortedSet<MatchSummary> matches;
	
	public MatchDataset (SortedSet <MatchSummary> matches){
		if (matches == null) {
			throw new IllegalArgumentException ("Matches cannot be null");
		}
		this.matches = new TreeSet<MatchSummary> (matches);
		
	}

	public SortedSet<MatchSummary> getMatches() {
		return matches;
	}

	public void setMatches(SortedSet<MatchSummary> matches) {
		this.matches = matches;
	}

	@Override
	public int hashCode() {
		return Objects.hash(matches);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MatchDataset other = (MatchDataset) obj;
		return Objects.equals(matches, other.matches);
	}

	@Override
	public String toString() {
		return "MatchDataset [matches=" + matches + "]";
	}
		
	public Double getAverageClicksByResult(String result) {
		return matches.stream()
				.filter( m -> m.result().equals(result.toUpperCase()))
				.mapToInt(m-> m.totalClicks())
				.average()
				.orElse(0.0);
	}
	
	public MatchSummary getMatchWithHighestClickRate() {
		return matches.stream()
				.max(Comparator.comparing( m -> (double) m.totalClicks()/ (m.timeMs() == 0 ? 1 : m.timeMs())))
				.orElseThrow();
	}

}
