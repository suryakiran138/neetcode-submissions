class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        List<Pair<Integer,Integer>> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new Pair<>(position[i],speed[i]));
        }
        list.sort((a,b)-> Integer.compare(b.getKey(),a.getKey()));
        Stack<Pair<Integer,Integer>> stack = new Stack<>();
        for(Pair<Integer,Integer> pair: list){
            //check if we can merge with stack top otherwise add
            if(!stack.isEmpty()){
                Pair<Integer,Integer> prev = stack.peek();
                double pTime = (target-prev.getKey())/(double)prev.getValue();
                double cTime = (target-pair.getKey())/(double)pair.getValue();
                if(cTime>pTime) {
                    stack.add(pair);
                }
            } else stack.add(pair);
        }
        return stack.size();
    }
}
