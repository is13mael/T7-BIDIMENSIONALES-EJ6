public class App {
    public static void main(String[] args) throws Exception {
                int[][] num = new int[6][10];

        //Números aleatorios entre 0 y 1000
        for(int i = 0; i < num.length; i++){
            for(int j = 0; j < num[i].length; j++){
                int aleatorio;

                do{
                    aleatorio = (int)(Math.random()*1001);
                }while(existe(num, aleatorio));

                num[i][j] = aleatorio;
            }
        }

        //Varaibles máximo  mínimo.
        int max = -1;
        int min = 1001;

        int filaMax = 0, colMax = 0;
        int filaMin = 0, colMin = 0;

        //BUscamos máximo y minimo
        for(int i = 0; i < num.length; i++){
            for(int j = 0; j < num[i].length; j++){
                if (num[i][j] > max) {
                    max = num[i][j];
                    filaMax= i;
                    colMax = j;
                }

                if (num[i][j] < min) {
                    min = num[i][j];
                    filaMin = i;
                    colMin = j;
                }
            }
        }

        //Mostrar matriz

        System.out.println("Matriz con la solución");
        for(int i = 0; i < num.length; i++){
            for(int j = 0; j < num[i].length; j++){
                System.out.printf("%4d ", num[i][j]);
            }
            System.out.println();
        }

        System.out.printf("Máximo: %d en posición (%d, %d)%n", max, filaMax, colMax);
        System.out.printf("Mínimo: %d en posición (%d, %d)%n", min, filaMin, colMin);
    }

    public static boolean existe(int[][] matriz, int valor){
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                if (matriz[i][j] == valor) {
                    return true;
                }
            }
        }

        return false;
    }
}