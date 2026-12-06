class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]){
                int index = stack.pop();
                int start = stack.isEmpty() ? 0 : stack.peek()+1;
                int area = heights[index]*(i-start);
                maxArea = Math.max(maxArea, area);
            }
            stack.push(i);
        }

        while(!stack.isEmpty()){
            int index = stack.pop();
            int start = stack.isEmpty() ? 0 : stack.peek()+1;
            int area = heights[index]*(n-start);
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}
