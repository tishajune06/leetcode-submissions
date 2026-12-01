class Solution {
    public String sortSentence(String s) {
        HashMap<Integer, String> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        String[] arr = s.split(" ");
        for(String w : arr){
            char c = w.charAt(w.length() - 1);
            int num = Character.getNumericValue(c);
            map.put(num, w.substring(0,w.length()-1));
        }
        TreeMap<Integer,String> sortedmap = new TreeMap<>(map);
        for(String f : sortedmap.values()){
            sb.append(f).append(" ");
        }
        return sb.toString().trim();
    }
}