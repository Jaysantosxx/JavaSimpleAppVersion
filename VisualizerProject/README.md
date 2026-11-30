# SAV — Sort Algorithm Visualizer

Visualizador em console que mostra, passo a passo, algoritmos de ordenação
(Bubble, Selection e Quick Sort) sobre listas de números ou letras, desenhadas
como colunas de asteriscos.

## Como executar

Requisitos: JDK 17+ e Maven.

```bash
mvn package
java -jar target/sort-algorithm-visualizer-1.0.0.jar t=n in=r r=8 a=quick
```

Sem Maven:

```bash
javac -d out $(find src/main -name '*.java')
java -cp out sav.Main t=c v=d,b,a,c o=za s=0
```

## Parâmetros

| Chave | Significado                         | Valores                              | Padrão                                   |
|-------|-------------------------------------|--------------------------------------|------------------------------------------|
| `a`   | Algoritmo                           | `bubble`, `selection`, `quick`       | `bubble`                                 |
| `t`   | Tipo dos elementos                  | `n` (números), `c` (letras)          | obrigatório                              |
| `o`   | Ordem                               | `az` (crescente), `za` (decrescente) | `az`                                     |
| `in`  | Origem dos dados                    | `r` (aleatória), outro = manual      | manual se houver `v=`, senão aleatória   |
| `r`   | Tamanho da lista aleatória          | inteiro > 0 (máx. 26 para letras)    | obrigatório se `in=r`                    |
| `v`   | Valores manuais separados por vírgula | `3,1,2` ou `d,b,a`                 | obrigatório se manual                    |
| `s`   | Pausa entre etapas (ms)             | inteiro ≥ 0                          | `500`                                    |

## Arquitetura

Arquitetura em **camadas com portas e adaptadores (hexagonal simplificada)**,
combinada com os padrões **Strategy**, **Factory/Registry** e **Observer**.
A regra de dependência é única: as setas apontam sempre para o domínio, nunca
para fora dele.

![alt text](savdrs.png)

```
src/main/java/sav/
├── Main.java                      raiz de composição (liga as peças)
├── cli/                           adaptador de entrada
│   └── ArgumentParser.java        chave=valor → VisualizationRequest (valida tudo)
├── application/                   casos de uso
│   ├── VisualizationService.java  gera dados, ordena, mostra cada etapa
│   ├── VisualizationRequest.java  pedido tipado e já validado
│   └── Pacer.java                 pausa entre etapas (injetável; nos testes não espera)
├── domain/                        regras puras, sem I/O
│   ├── SortOrder.java
│   ├── algorithm/                 Strategy + Registry
│   │   ├── SortAlgorithm.java, SortObserver.java, SortAlgorithms.java
│   │   └── BubbleSort.java, SelectionSort.java, QuickSort.java
│   └── element/                   Strategy por tipo de elemento
│       ├── ElementKind.java, ElementKinds.java
│       └── NumberKind.java, CharKind.java
└── render/                        adaptador de saída
    └── ConsoleRenderer.java
```

### Como estender

- **Novo algoritmo:** criar a classe implementando `SortAlgorithm` e registrá-la
  em `SortAlgorithms`. Nenhum outro arquivo muda.
- **Novo tipo de elemento** (ex.: `double`, `String`): implementar `ElementKind<T>`
  e adicionar um `case` em `ElementKinds`.
- **Nova saída** (ex.: interface gráfica): criar outro renderizador que consome
  o mesmo `SortObserver`; o domínio não é alterado.

## Testes

```bash
mvn test
```

Cobrem a correção dos três algoritmos (listas aleatórias, ambas as ordens, vazia,
um elemento), a validação dos argumentos e o fluxo completo do caso de uso.
