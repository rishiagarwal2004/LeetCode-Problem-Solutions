class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character>set = new HashSet<>();
        for(char ch : s.toCharArray()){
            set.add(ch);
        }
        int count = set.size();
        if(count <= k){
            return 0;
        }else {
    HashMap<Character, Integer> map = new HashMap<>();

    for(char ch : s.toCharArray()){
        map.put(ch, map.getOrDefault(ch, 0) + 1);
    }

    ArrayList<Integer> list = new ArrayList<>(map.values());
    Collections.sort(list);

    int del = count - k;
    int ans = 0;

    for(int i = 0; i < del; i++){
        ans += list.get(i);
    }

    return ans;
}
        
    }
}