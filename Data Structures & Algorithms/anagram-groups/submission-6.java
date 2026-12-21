class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String, ArrayList<String>> groups = new HashMap<>();
        for(String str : strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String sorted = new String(arr);

            groups.putIfAbsent(sorted, new ArrayList<String>());
            groups.get(sorted).add(str);
        }
        List<List<String>> res = new ArrayList<>();
        for(String str : groups.keySet()){
            res.add(groups.get(str));
        }
        return res;
    }
}
