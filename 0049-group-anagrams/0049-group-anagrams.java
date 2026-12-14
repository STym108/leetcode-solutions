class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    Map<String,List<Integer>>mp=new HashMap<>();

    for(int i=0;i<strs.length;i++){
     char[] chararr=strs[i].toCharArray();
     Arrays.sort(chararr);
     String sortedstr=new String(chararr);
     if(!mp.containsKey(sortedstr)){
        mp.put(sortedstr,new ArrayList<>());
     }
    mp.get(sortedstr).add(i);
    }
    List<List<String>>ls=new ArrayList<>();
    for(List<Integer> arr:mp.values()){
    List<String>templs=new ArrayList<>();
    for(int ele:arr){
    templs.add(strs[ele]);
    }
    ls.add(templs);
    }
    return ls;

    }
}