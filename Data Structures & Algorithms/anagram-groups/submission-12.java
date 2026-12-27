class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> groupList= new HashMap<>();

        for(int i=0;i<strs.length;i++){
            char[] sortWord= strs[i].toCharArray();
            Arrays.sort(sortWord);

            if(groupList.containsKey(new String(sortWord))){
                groupList.get(new String(sortWord)).add(strs[i]);
            }else {
                groupList.put(new String(sortWord),(new ArrayList<String>()));
                groupList.get(new String(sortWord)).add(strs[i]);
            }
        }

        List<List<String>> result = new ArrayList<>();
     
        for(String key: groupList.keySet()){
           result.add(groupList.get(key));
        }

        return result;
    }
}
