package com.cdac;

public class CheckAnagram {
	
	public static void main(String[] args) {
        String a = "listen";
        String b = "silent";
        boolean anagram = true;

        if (a.length() != b.length()) {
            anagram = false;
        } else {
            boolean[] visited = new boolean[b.length()];

            for (int i = 0; i < a.length(); i++) {
                boolean found = false;

                for (int j = 0; j < b.length(); j++) {
                    if (a.charAt(i) == b.charAt(j) && !visited[j]) {
                        visited[j] = true;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    anagram = false;
                    break;
                }
            }
        }

        if (anagram) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}



	


