class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> st = new HashSet<>();

        for(int bulb:bulbs){
            if(!st.add(bulb)){
                st.remove(bulb);
            }
        }
        List<Integer> ans = new ArrayList<>(st);
        Collections.sort(ans);

        return ans;
    }
}