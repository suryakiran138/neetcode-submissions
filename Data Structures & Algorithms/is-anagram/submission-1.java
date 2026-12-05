class Solution {
    public boolean isAnagram(String s, String t) {
        char[] c1 = s.toCharArray();
        char[] c2 = t.toCharArray();
        //System.out.println("c1: "+Arrays.toString(c1)+" c2: "+Arrays.toString(c2));
        Arrays.sort(c1);
        Arrays.sort(c2);
        //System.out.println("c1: "+Arrays.toString(c1)+" c2: "+Arrays.toString(c2));
        return Arrays.equals(c1,c2);

    }
}
