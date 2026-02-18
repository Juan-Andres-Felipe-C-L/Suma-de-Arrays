public class Suma {
     public static void main(String[] args) {
        int[] array1 = {5, 10, 15};
        int[] array2 = {2, 4, 6};
        int[] arrayResultado = new int[3];
        for(int i = 0; i < array1.length; i++){
            arrayResultado[i] = array1[i] + array2[i];
        }
        System.out.print("\nLa suma de los números de el array1 y el array2 son: ");
        for(int i = 0; i < arrayResultado.length; i++) {
            System.out.print(arrayResultado[i] + ", ");
        }

        //RESULTADO: La suma de los números de el array1 y el array2 son: 7, 14, 21,
     }
}
