class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String, List<String>> groups = new HashMap<>();
        
        for(String str : strs){
            char[] temp = str.toCharArray();
            Arrays.sort(temp);
            String sorted = new String(temp);
            groups.putIfAbsent(sorted, new ArrayList<String>());
            groups.get(sorted).add(str);
        }

        List<List<String>> res = new ArrayList<List<String>>();
        for(String key : groups.keySet()){
            res.add(groups.get(key));
        }

        return res;
    }
}
