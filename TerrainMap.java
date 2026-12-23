// Saddle point in a matrix is an element which is minimum in its row and maximum in its column.

public class TerrainMap {
    static void findSaddlePoint(int [][] arr){
        int n = arr.length;


        // each row
        for(int i=0;i<n;i++){
            int min =arr[i][0];
            int col = 0;
           
            //minimum in row
            for(int j=1;j<n;j++){
                if(arr[i][j]<min){
                    min =arr[i][j];
                    col =j;
                }
            }

            // maximum in column
            boolean isSaddle =true;

            for(int k=0;k<n;k++){
                if(arr[k][col]>min){
                    isSaddle = false;
                    break;
                }
            }

            // print saddle point
            if(isSaddle){
                System.out.println("Saddle Point: "+min);
                System.out.println("Row: "+(i+1));
                System.out.println("Column: "+(col+1));
                return;
        }
    }
    System.out.println("No Saddle Point Found");
    }

    public static void main(String[] args){
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        findSaddlePoint(arr);
    }
}
