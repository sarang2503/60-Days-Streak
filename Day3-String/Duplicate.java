public class Duplicate {
    public static void main(String[] args){
        int []arr={2,5,3,7,6,5,3,2,1,3,5,9,8};
        int [][]mat=new int[arr.length][2];
        int k=0;
        for(int i: arr){
            mat[k][0]=i;
            mat[k][1]=0;
            k++;    
        }
        for(int i: arr){
            for(int[] j: mat){
                if(j[0]==i){
                    j[1]++;
                }
            }
        }
        for(int []i:mat){
            System.out.println(i[0] +" appears "+ i[1]+" times");
        }

    }
}
