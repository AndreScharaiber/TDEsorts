# TDEsorts

Link para a tabela: https://docs.google.com/spreadsheets/d/1dyOYatIdW3G0P4m3utA1GxTN7ZJqiiqW8jFd5cRuUG0/edit?usp=sharing

Análise de Desempenho dos Algoritmos de Ordenação

Os testes realizados demonstram a eficiência dos algoritmos apresentados em sala. Desta forma, foi possível fazer uma análise efetiva, comparando diferentes sistemas de sorts.
Os resultados são baseados em 2 métricas principais: Trocas (quantidade de movimentações de dados) e Iterações (quantidade de passagens executadas nos vetores).

Com relação às trocas, o óbvio vencedor é o Selection Sort, sendo o mais eficiente mesmo no pior cenário possível, necessitando de apenas 10 trocas, o que representa o número mínimo logicamente possível.
O Bucket Sort apresentou entre 0 e 7 trocas, mas, devido à imprecisão dos dados, é impossível afirmar com certeza sua real eficiência.
O Comb Sort vem logo atrás, apresentando uma contagem razoável de trocas (entre 18 e 22), ainda assim muito menor que a dos algoritmos da família Bubble (que chegam a ultrapassar 190 trocas em alguns casos).

Já considerando as iterações, o resultado é indiscutível: o Bucket Sort apresenta o melhor desempenho.
Finalizando em apenas uma iteração, seus concorrentes mais próximos são o Cocktail Sort e, impressionantemente, o simples Bubble Sort, ambos também precisando de apenas uma iteração no melhor caso.
Entretanto, quando analisamos os demais vetores, a diferença entre eles se torna evidente — provando que a velocidade do Bucket Sort é realmente incomparável.

Mas, levando em conta uma média equilibrada, o vencedor geral é o Comb Sort. Ele não é o melhor absoluto em nenhum dos dois critérios, mas apresenta o melhor equilíbrio entre desempenho e velocidade. Mesmo com pequenas falhas, sua funcionalidade o coloca à frente dos demais algoritmos, principalmente pela sua versatilidade.

Por fim, vale mencionar que o Selection Sort ainda é a melhor escolha quando a prioridade está na economia de movimentações.
No entanto, pela sua robustez e capacidade de lidar com diferentes tipos de dados, o Comb Sort se mostra mais confiável no geral, sendo o algoritmo mais equilibrado entre tempo e custo de execução. Portanto, a análise mostra que o Comb Sort é o algoritmo mais equilibrado dentre os estudados para uso geral.
