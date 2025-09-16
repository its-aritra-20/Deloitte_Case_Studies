package StringBasics;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;

public class Problems {
	public void reverseString(String str) {
		String rev="";
		int l=str.length()-1;
		while(l>=0) {
			rev+=str.charAt(l);
			l--;
		}
		System.out.println(rev);
	}
	public void isPallindrome(String str) {
		String str1=str;
		int l=str1.length()-1;
		while(l>=0) {
			if(str1.charAt(l)==str.charAt(str.length()-1-l)) {
				l--;
				continue;
			}
			else {
				System.out.println("Not Pallindrome");
				return;
			}
		}
		System.out.println(str+" is pallindrome");
		return;
	}
	
	public void findFrequency(String str) {
		Map<Character,Integer> freq=new TreeMap<Character,Integer>();
		for(char c:str.toCharArray()) {
			if(freq.containsKey(c)) {
				int n=freq.get(c);
				freq.put(c, n+1);
				continue;
			}
			freq.put(c, 1);
		}
		for(Map.Entry<Character,Integer> e:freq.entrySet()) {
			System.out.println("Character: "+e.getKey()+" Count: "+e.getValue());
		}
	}
	public void removeDuplicates(String str) {
		LinkedHashSet<Character> s=new LinkedHashSet<Character>();
		for(char c:str.toCharArray()) {
			s.add(c);
		}
		Iterator<Character> i=s.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}
	public void isAnagram(String str1,String str2) {
		if(str1.length()!=str2.length()) {
			System.out.println("Not Anagram");
			return;
		}
		char[] arr1=str1.toCharArray();
		char[] arr2=str2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if(Arrays.equals(arr1,arr2)) {
			System.out.println("Anagram");
			return;
		}
		System.out.println("Not a anagram");
	}
	
}
