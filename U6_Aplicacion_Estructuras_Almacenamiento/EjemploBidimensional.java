public class EjemploBidimensional {

    static void main() {

        int[][] numeros = new int[3][4];

        for(int i = 0; i < 3; ++i){

            for(int j = 0; j < 4; ++j) {

                numeros[i][j] = (int)(Math.random() * 100 +1);
            }
        }

        for(int i = 0; i < 3; ++i){

            for(int j = 0; j < 4; ++j) {

                System.out.print(numeros[i][j] +"\t") ;
            }

            System.out.println();
        }
    }
}
