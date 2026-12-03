class Solution {
    public int[] nextSmallerElement(int[]heights){
        Stack<Integer> st = new Stack<>() ;
        int [] nse = new int[heights.length] ;
        for(int i = heights.length-1; i>=0 ; i--){
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop() ;
            }
            if(st.isEmpty()){
                nse[i] = heights.length ;
            } else {
                nse[i] = st.peek() ;
            }
            st.push(i) ;
        }
        return nse ;
    }

      public int[] pvsSmallerElement(int[]heights){
         Stack<Integer> st = new Stack<>() ;
        int [] pse = new int[heights.length] ;
        for(int i = 0; i<heights.length ; i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                st.pop() ;
            }
            if(st.isEmpty()){
                pse[i] = -1 ;
            } else {
                pse[i] = st.peek() ;
            }
            st.push(i) ;
        }
        return pse ;
    }
    
    public int largestRectangleArea(int[] heights) {
        int [] nse= nextSmallerElement(heights) ;
        int [] pse= pvsSmallerElement(heights) ;

        int maxArea = 0 ;

        for(int i = 0 ; i<heights.length ; i++){
            int area = (nse[i]-pse[i]-1)*heights[i] ;
            maxArea = Math.max(maxArea , area);
        }
        return maxArea ;
    }
}