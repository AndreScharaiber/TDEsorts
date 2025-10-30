public class Main {

    public static int[] vetor1 = {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};
    public static int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};
    public static int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

    public static void imprimirResultado(String algoritmo, resultado res, int tamanho) {
        System.out.println("algoritmo: " + algoritmo);
        System.out.println("iteracoes: " + res.iteracoes);
        System.out.println("trocas: " + res.trocas);

        System.out.print("vetor fim: [");
        if (res.vetorfim != null) {
            for (int i = 0; i < tamanho; i++) {
                System.out.print(res.vetorfim[i] + (i < tamanho - 1 ? ", " : ""));
            }
        }
        System.out.println("]");
    }


    public static void main(String[] args) {

        int tamanho = vetor1.length;
        Sorts algos = new Sorts();

        System.out.println("Testes dos algorítmos");

        imprimirResultado("Selection Sort 1", algos.selectionsort(tamanho, vetor1), tamanho);
        imprimirResultado("Bubble Sort 1", algos.bubblesortotimizado(tamanho, vetor1), tamanho);
        imprimirResultado("Cocktail Sort 1", algos.cocktailsort(tamanho, vetor1), tamanho);
        imprimirResultado("Gnome Sort 1", algos.gnomesort(tamanho, vetor1), tamanho);
        imprimirResultado("Comb Sort 1", algos.combsort(tamanho, vetor1), tamanho);
        imprimirResultado("Bucket Sort 1", algos.bucketsort(tamanho, vetor1), tamanho);
        imprimirResultado("Selection Sort 2", algos.selectionsort(tamanho, vetor2), tamanho);
        imprimirResultado("Bubble Sort 2", algos.bubblesortotimizado(tamanho, vetor2), tamanho);
        imprimirResultado("Cocktail Sort 2", algos.cocktailsort(tamanho, vetor2), tamanho);
        imprimirResultado("Gnome Sort 2", algos.gnomesort(tamanho, vetor2), tamanho);
        imprimirResultado("Comb Sort 2", algos.combsort(tamanho, vetor2), tamanho);
        imprimirResultado("Bucket Sort 2", algos.bucketsort(tamanho, vetor2), tamanho);
        imprimirResultado("Selection Sort 3", algos.selectionsort(tamanho, vetor3), tamanho);
        imprimirResultado("Bubble Sort 3", algos.bubblesortotimizado(tamanho, vetor3), tamanho);
        imprimirResultado("Cocktail Sort 3", algos.cocktailsort(tamanho, vetor3), tamanho);
        imprimirResultado("Gnome Sort 3", algos.gnomesort(tamanho, vetor3), tamanho);
        imprimirResultado("Comb Sort 3", algos.combsort(tamanho, vetor3), tamanho);
        imprimirResultado("Bucket Sort 3", algos.bucketsort(tamanho, vetor3), tamanho);
    }
}