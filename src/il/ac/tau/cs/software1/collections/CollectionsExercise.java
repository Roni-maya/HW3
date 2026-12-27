package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet()) {
				result.put(c, maxCount(mapsList, c));
			}
		}
		return result;
	}
	private static int maxCount(List<Map<Character, Set<String>>> mapsList, Character c) {
		Map<String, Integer> counts = new HashMap<>();
		int max = 0;
		for (Map<Character, Set<String>> map : mapsList) {
			if (map.containsKey(c)) {
				for (String str : map.get(c)) {
					int count = counts.getOrDefault(str, 0) + 1;
					counts.put(str, count);
					max = Math.max(max, count);
				}
			}
		}
		return max;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));
		return result;
	}
}