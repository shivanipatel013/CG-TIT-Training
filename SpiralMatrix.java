public class SpiralMatrix {
    static void spiralPrint(int[][] arr) {
        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;

        System.out.print("Spiral Order: [");

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                System.out.print(arr[top][i] + " ");
            }
            top++;

            for(int i=top;i<=bottom;i++){
                System.out.print(arr[i][right]+" ");
            }
            right--;

            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.print(arr[bottom][i]+" ");
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(arr[i][left]+" ");
                }
                left++;
            }
            System.out.print("]");
        }
    }

    public static void main(String[] args) {
        int[][] arr = { {1, 2, 3},{4, 5, 6},{7, 8, 9}};
        spiralPrint(arr);
    }
}


public class A16_L2_SpiralShelfWalk {
         public static void main(String[] args) {
                     int[][] g = { {1,2,3}, {4,5,6}, {7,8,9} };
                    int top = 0, bot = 2, left = 0, right = 2, cnt = 0; 
                    System.out.print("Spiral Order: [");         
                    while (top <= bot && left <= right) {             
                        for (int c = left; c <= right; c++) 
                            System.out.print((cnt++ > 0 ? ", " : "") + g[top][c]);
                         top++;            
                        for (int r = top; r <= bot; r++) 
                            System.out.print(", " + g[r][right]); 
                        right--;             
                        if (top <= bot) {
                             for (int c = right; c >= left; c--) 
                                System.out.print(", " + g[bot][c]); 
                            bot--; }             
                            if (left <= right) { 
                                for (int r = bot; r >= top; r--) 
                                    System.out.print(", " + g[r][left]); 
                                left++; }        
                             }         
                             System.out.println("]");     
                   
                            } }