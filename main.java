public class matrisTranspozu {
    public static void main(String[] args) {
        int[][] matris = {
                {1,2,3},
                {4,5,6},
        };
        int satir = matris.length;
        int sutun = matris[0].length;


        int[][] transpoze = new int[sutun][satir];

        for(int i = 0;i <satir;i++){
            for(int j = 0; j <sutun; j++){
                transpoze[j][i] = matris[i][j];
            }
        }

        System.out.println("Matris : ");
        printMatrix(matris);

        System.out.println("Transpoze : ");
        printMatrix(transpoze);
    }

    public static void printMatrix(int[][] matrix){
        for(int [] rows  : matrix){
            for(int col : rows){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
