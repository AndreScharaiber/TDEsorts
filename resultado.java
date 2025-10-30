class resultado {
    public long trocas;
    public long iteracoes;
    public int[] vetorfim;

    public resultado(long trocas, long iteracoes, int[] vetorlocal) {
        this.trocas = trocas;
        this.iteracoes = iteracoes;
        this.vetorfim = new int[vetorlocal.length];
        for(int k=0; k < vetorlocal.length; k++) {
            this.vetorfim[k] = vetorlocal[k];
        }
    }
}