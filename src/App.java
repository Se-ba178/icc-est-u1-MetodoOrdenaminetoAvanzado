public class App {
    public static void main(String[] args) throws Exception {
        Merge ordenador = new Merge();

        // 2. Crear un arreglo de prueba (puedes usar los números de la pizarra)
        int[] miArreglo = {8, 3, 5,1, 9,6};

        // Mostrar el arreglo original
        System.out.println("Arreglo original:");
        ordenador.imprimirArreglo(miArreglo);

        // 3. Llamar al método mergeSort a través de la instancia
        ordenador.mergeSort(miArreglo);

        // 4. Mostrar el arreglo ordenado
        System.out.println("\nArreglo ordenado con Merge Sort:");
        ordenador.imprimirArreglo(miArreglo);
    }
      
   
}
