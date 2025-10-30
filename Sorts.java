public class Sorts {

    static class node {
        int chave;
        node prox;

        public node(int chave) {
            this.chave = chave;
            this.prox = null;
        }
    }

    public int[] copiarvetor(int[] vetororiginal, int tamanho) {
        int[] vetorlocal = new int[tamanho];
        for (int k = 0; k < tamanho; k++) {
            vetorlocal[k] = vetororiginal[k];
        }
        return vetorlocal;
    }

    public float[] copiarvetorfloat(float[] vetororiginal, int tamanho) {
        float[] vetorlocal = new float[tamanho];
        for (int k = 0; k < tamanho; k++) {
            vetorlocal[k] = vetororiginal[k];
        }
        return vetorlocal;
    }

    public long insertionsortlist(node head) {
        if (head == null || head.prox == null) {
            return 0;
        }

        long trocaslocais = 0;
        node sorted = null;
        node current = head;

        while (current != null) {
            node next = current.prox;

            if (sorted == null || current.chave < sorted.chave) {
                current.prox = sorted;
                sorted = current;
            } else {
                node search = sorted;
                while (search.prox != null && search.prox.chave <= current.chave) {
                    search = search.prox;
                }
                current.prox = search.prox;
                search.prox = current;
                trocaslocais++;
            }
            current = next;
        }

        return trocaslocais;
    }

    public resultado selectionsort(int tamanho, int[] vetor) {
        long trocas = 0;
        long iteracoes = 0;
        int temp;
        int[] vetorlocal = copiarvetor(vetor, tamanho);

        for (int i = 0; i < tamanho - 1; i++) {
            iteracoes++;
            int minindex = i;

            for (int j = i + 1; j < tamanho; j++) {
                if (vetorlocal[j] < vetorlocal[minindex]) {
                    minindex = j;
                }
            }

            if (minindex != i) {
                temp = vetorlocal[i];
                vetorlocal[i] = vetorlocal[minindex];
                vetorlocal[minindex] = temp;
                trocas++;
            }
        }
        return new resultado(trocas, iteracoes, vetorlocal);
    }

    public resultado bubblesortotimizado(int tamanho, int[] vetor) {
        long trocas = 0;
        long iteracoes = 0;
        int temp;
        boolean trocou;
        int[] vetorlocal = copiarvetor(vetor, tamanho);

        for (int i = 0; i < tamanho - 1; i++) {
            iteracoes++;
            trocou = false;

            for (int j = 0; j < tamanho - 1 - i; j++) {

                if (vetorlocal[j] > vetorlocal[j + 1]) {
                    temp = vetorlocal[j];
                    vetorlocal[j] = vetorlocal[j + 1];
                    vetorlocal[j + 1] = temp;

                    trocas++;
                    trocou = true;
                }
            }

            if (!trocou) {
                break;
            }
        }
        return new resultado(trocas, iteracoes, vetorlocal);
    }

    public resultado cocktailsort(int tamanho, int[] vetor) {
        long trocas = 0;
        long iteracoes = 0;
        int temp;
        boolean trocou = true;
        int inicio = 0;
        int fim = tamanho - 1;
        int[] vetorlocal = copiarvetor(vetor, tamanho);

        while (trocou) {
            iteracoes++;
            trocou = false;

            for (int i = inicio; i < fim; i++) {
                if (vetorlocal[i] > vetorlocal[i + 1]) {
                    temp = vetorlocal[i];
                    vetorlocal[i] = vetorlocal[i + 1];
                    vetorlocal[i + 1] = temp;
                    trocas++;
                    trocou = true;
                }
            }

            if (!trocou) {
                break;
            }

            trocou = false;
            fim--;

            for (int i = fim; i > inicio; i--) {
                if (vetorlocal[i] < vetorlocal[i - 1]) {
                    temp = vetorlocal[i];
                    vetorlocal[i] = vetorlocal[i - 1];
                    vetorlocal[i - 1] = temp;
                    trocas++;
                    trocou = true;
                }
            }

            inicio++;
        }
        return new resultado(trocas, iteracoes, vetorlocal);
    }

    public resultado gnomesort(int tamanho, int[] vetor) {
        long trocas = 0;
        long iteracoes = 0;
        int temp;
        int i = 0;
        int[] vetorlocal = copiarvetor(vetor, tamanho);

        while (i < tamanho) {
            iteracoes++;

            if (i == 0 || vetorlocal[i - 1] <= vetorlocal[i]) {
                i++;
            } else {
                temp = vetorlocal[i];
                vetorlocal[i] = vetorlocal[i - 1];
                vetorlocal[i - 1] = temp;

                trocas++;
                i--;
            }
        }
        return new resultado(trocas, iteracoes, vetorlocal);
    }

    public resultado combsort(int tamanho, int[] vetor) {
        long trocas = 0;
        long iteracoes = 0;
        double shrink_factor = 1.3;
        int[] vetorlocal = copiarvetor(vetor, tamanho);
        int gap = tamanho;
        boolean trocou = true;

        while (gap != 1 || trocou) {
            iteracoes++;

            gap = (int) (gap / shrink_factor);
            if (gap < 1) {
                gap = 1;
            }

            trocou = false;
            int temp;

            for (int i = 0; i < tamanho - gap; i++) {
                int j = i + gap;

                if (vetorlocal[i] > vetorlocal[j]) {
                    temp = vetorlocal[i];
                    vetorlocal[i] = vetorlocal[j];
                    vetorlocal[j] = temp;

                    trocas++;
                    trocou = true;
                }
            }
        }
        return new resultado(trocas, iteracoes, vetorlocal);
    }

    public resultado bucketsort(int tamanho, int[] vetor) {
        long trocas = 0;
        long iteracoes = 1;

        int[] vetorlocal = copiarvetor(vetor, tamanho);

        int maxVal = Integer.MIN_VALUE;
        for (int val : vetorlocal) {
            if (val > maxVal) {
                maxVal = val;
            }
        }
        if (tamanho <= 1 || maxVal < 1) {
            return new resultado(trocas, iteracoes, vetorlocal);
        }

        int k = tamanho;
        node[] buckets = new node[k];
        for (int i = 0; i < tamanho; i++) {
            int valor = vetorlocal[i];

            int indice = (int) (valor * k / (maxVal + 1.0f));

            node novonode = new node(valor);
            novonode.prox = buckets[indice];
            buckets[indice] = novonode;
        }

        for (int i = 0; i < k; i++) {
            trocas += insertionsortlist(buckets[i]);
        }
        int c = 0;
        for (int i = 0; i < k; i++) {
            node current = buckets[i];
            while (current != null) {
                vetorlocal[c++] = current.chave;
                current = current.prox;
            }
        }

        return new resultado(trocas, iteracoes, vetorlocal);
    }
}