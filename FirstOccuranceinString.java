package youtube.practice.questions;

public class FirstOccuranceinString {

	public static void main(String[] args) {

		String str1 = "Flower is the best";

		String haystack = "atusonlpatelatulsonaliamritesh";
		String needle = "sona";

		System.out.println(FirstOccurance(haystack, needle));

	}

	private static int FirstOccurance(String haystack, String needle) {

		int j = 0;
		for (int i = 0; i < haystack.length() - 1; i++) {

			if (needle.charAt(0) == haystack.charAt(i)
					&& (haystack.substring(i, i + needle.length()).equalsIgnoreCase(needle))) {

				return i;

			}

		}
		return -1;
	}

}
