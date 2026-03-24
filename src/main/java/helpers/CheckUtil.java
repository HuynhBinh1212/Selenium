package helpers;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CheckUtil {

	public static boolean isNullOrEmpty(Object value) {
		return value == null || (value instanceof String && "".equals(value.toString().trim()));
	}

	public static boolean isNullOrEmptyCollection(Collection collection) {
		return isNullOrEmpty(collection) || collection.isEmpty();
	}

	public static Map.Entry<String, Integer> checkDuplicateElement(List<String> data) {
		String key;
		Map<String, Integer> checkDuplicateMap;

		checkDuplicateMap = new HashMap<>();
		for (String item : data) {
			key = item.toLowerCase();

			if (!checkDuplicateMap.containsKey(key)) {
				checkDuplicateMap.put(item.toLowerCase(), 1);
			} else {
				checkDuplicateMap.put(key, checkDuplicateMap.get(key) + 1);
			}
		}
		for (Map.Entry<String, Integer> entry : checkDuplicateMap.entrySet()) {
			if (entry.getValue() > 1) {
				return entry;
			}
		}

		return null;
	}

	public static boolean isEquals(String o1, String o2) {
		if (isNullOrEmpty(o1)
				&& isNullOrEmpty(o2)) {
			return true;
		}
        return !isNullOrEmpty(o1)
                && o1.equals(o2);
    }
	public static boolean isNullOrEmptyMap(Map <? , ?> map) {
		return (map == null || map.isEmpty());
	}
}
