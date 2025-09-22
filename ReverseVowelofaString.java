package youtube.practice.questions;

public class ReverseVowelofaString {

	public static void main(String[] args) {

		String str = "hello";

		System.out.println(ReverseVowel(str));
	}

	private static String ReverseVowel(String str) {

		char[] c = str.toCharArray();
		int start = 0;
		int end = str.length() - 1;

		while (start < end) {
			if (!IsVowel(c[start])) {

				start++;
			} else if (!IsVowel(c[end])) {
				end--;

			} else {
				char temp = c[start];
				c[start] = c[end];
				c[end] = temp;
				start++;
				end--;

			}
		}
//		System.out.println(c);
		return String.valueOf(c);
	}

	private static boolean IsVowel(char c) {

		if (c == 'a' ||c == 'e'||c == 'i' ||c == 'o' ||c == 'u' | c == 'A' ||c == 'E' || c =='I' || c =='O' ||c == 'U') {

			return true;
		}

		return false;
	}

}
