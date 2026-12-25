package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
					result.put(c, 0);
				}
				Map<String, Integer> stringCounts = counts.get(c);
				for (String s : dict.get(c)) {
					int count = stringCounts.getOrDefault(s,0) + 1;
					stringCounts.put(s, count);
					if (count > result.get(c)) {
						result.put(c, count);
					}
				}
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new CosComparator(p));
		return result;
	}

	private static class CosComparator implements Comparator<Integer> {
		private int p;

		public CosComparator(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	}
}
