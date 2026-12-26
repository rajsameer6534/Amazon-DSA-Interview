class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer>mp=new HashMap<>();
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);
        }
        List<Integer>ans=new ArrayList<>();
        for(Map.Entry<Integer,Integer>entity:mp.entrySet()){
            int num=entity.getKey();
            int freq=entity.getValue();
            if(freq%2!=0) ans.add(num);
        }
        Collections.sort(ans);
        return ans;
    }
}