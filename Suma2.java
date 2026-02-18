public class Suma2 {
    public static void main(String[] args) {
        String[] array1 = {"Hola ", "soy"};
        String[] array2 = {"Cristián, ", " Juan Andrés Felipe."};
       String[] arrayResultado = new String[2];
        for(int i = 0; i < array1.length; i++){
            arrayResultado[i] = array1[i] + array2[i];
        }
        System.out.print("\nLa suma de los números de el array1 y el array2 son: ");
        for(int i = 0; i < arrayResultado.length; i++) {
            System.out.print(arrayResultado[i]);
        }

        //RESULTADO: La suma de los números de el array1 y el array2 son: Hola Cristián, soy Juan Andrés Felipe.
    }
}
