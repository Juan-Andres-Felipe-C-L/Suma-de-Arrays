public class Resta {
    public static void main(String[] args) {
        int[] array1 = {20000000, 80000000, 50000000};
        int[] array2 = {200, 400, 600};
        int[] arrayResultado = new int[3];
        for(int i = 0; i < array1.length; i++){
            arrayResultado[i] = array1[i] - array2[i];
        }
        System.out.print("\nLa resta de los números de el array1 y el array2 son: ");
        for(int i = 0; i < arrayResultado.length; i++) {
            System.out.print(arrayResultado[i] + ", ");
        }

        //RESULATDO: La resta de los números de el array1 y el array2 son: 19999800, 79999600, 49999400,
    }
}
