<div align="center">

# 📊 Sort Algorithm Visualizer

**Veja a mágica da ordenação acontecer, passo a passo, diretamente no seu terminal.**

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Architecture](https://img.shields.io/badge/Architecture-Hexagonal%20%2F%20Clean-blueviolet?style=for-the-badge)](#-arquitetura--design-patterns)
[![Tests](https://img.shields.io/badge/Tests-JUnit-25A162?style=for-the-badge&logo=junit5&logoColor=white)](#-testes-automatizados)

<br/>

> *"Algoritmos deixam de ser abstratos quando você consegue enxergar cada troca acontecendo diante dos seus olhos."*

</div>

---

## 🎯 Sobre o Projeto

O **Sort Algorithm Visualizer** é um visualizador em console desenvolvido em **Java 17+** que transforma listas de números ou letras em **gráficos de barras feitos de asteriscos (`*`)**, animando cada comparação e troca em tempo real.

Ideal para estudantes de Ciência da Computação, entusiastas de estruturas de dados e desenvolvedores que desejam observar na prática a diferença de comportamento e eficiência entre os principais algoritmos de ordenação.

### ✨ Demonstração Visual no Console

```text
Algoritmo: QUICK SORT | Ordem: CRESCENTE (az) | Passo: 04

  *
  *     *
  *  *  *     *
  *  *  *  *  *
 [4][2][3][1][2]  --->  Ordenando...
```

---

## 🚀 Como Executar

### 📋 Pré-requisitos
* **JDK 17** ou superior instalado.
* **Apache Maven** (opcional, mas recomendado).

### 1️⃣ Clonando o Repositório
```bash
git clone https://github.com/Jaysantosxx/JavaSimpleAppVersion.git
cd JavaSimpleAppVersion/VisualizerProject
```

### 2️⃣ Executando com Maven (Recomendado)
Compile, empacote e execute o `.jar` gerado:
```bash
mvn package
java -jar target/sort-algorithm-visualizer-1.0.0.jar t=n in=r r=8 a=quick
```

### 3️⃣ Executando sem Maven (Java Puro)
Compile manualmente os arquivos `.java` e execute a classe principal:
```bash
javac -d out $(find src/main -name '*.java')
java -cp out sav.Main t=c v=d,b,a,c o=za s=0
```

---

## 🎛️ Painel de Controle (Parâmetros CLI)

Você controla toda a execução passando argumentos no formato `chave=valor` diretamente na linha de comando:

| Chave | Parâmetro | Valores Aceitos | Padrão |
| :---: | :--- | :--- | :--- |
| **`a`** | **Algoritmo** | `bubble`, `selection`, `quick` | `bubble` |
| **`t`** | **Tipo de Dado** | `n` (números), `c` (letras) | **Obrigatório** |
| **`o`** | **Ordenação** | `az` (crescente), `za` (decrescente) | `az` |
| **`in`** | **Origem dos Dados** | `r` (aleatória), ou qualquer outro valor (manual) | Manual (se houver `v=`), senão Aleatória |
| **`r`** | **Tamanho da Lista** | Inteiro `> 0` *(máx. `26` para letras)* | **Obrigatório** se `in=r` |
| **`v`** | **Valores Manuais** | Lista separada por vírgulas (ex: `3,1,2` ou `d,b,a`) | **Obrigatório** se manual |
| **`s`** | **Velocidade (Pausa)** | Tempo em milissegundos (`inteiro ≥ 0`) | `500` |

### 💡 Exemplos Práticos de Uso

* **Quick Sort com 10 números aleatórios:**
  ```bash
  java -jar target/sort-algorithm-visualizer-1.0.0.jar t=n in=r r=10 a=quick
  ```
* **Bubble Sort decrescente com letras específicas e animação rápida (150ms):**
  ```bash
  java -jar target/sort-algorithm-visualizer-1.0.0.jar t=c v=z,a,m,b,k o=za a=bubble s=150
  ```
* **Selection Sort instantâneo (sem pausa entre frames):**
  ```bash
  java -jar target/sort-algorithm-visualizer-1.0.0.jar t=n v=5,1,4,2,8 a=selection s=0
  ```

---

## 🏗️ Arquitetura & Design Patterns

O projeto foi construído aplicando **Arquitetura Hexagonal Simplificada (Portas e Adaptadores)** combinada com os padrões **Strategy**, **Factory/Registry** e **Observer**.

> **Regra de Ouro da Dependência:** Todas as setas apontam exclusivamente para o **Domínio**. O núcleo de negócio não conhece console, argumentos de terminal ou tempo de espera.

<div align="center">
  <img src="savdrs.png" alt="Diagrama de Arquitetura do SAV" width="750"/>
  <p><em>Diagrama estrutural de camadas e fluxo de dependências do SAV.</em></p>
</div>

### 📂 Estrutura de Diretórios

```text
src/main/java/sav/
├── Main.java                      # 🔌 Raiz de composição (injeção de dependências)
├── cli/                           # 📥 Adaptador de Entrada
│   └── ArgumentParser.java        #    Converte e valida chave=valor → VisualizationRequest
├── application/                   # ⚙️ Camada de Aplicação (Casos de Uso)
│   ├── VisualizationService.java  #    Orquestra a geração, ordenação e exibição
│   ├── VisualizationRequest.java  #    DTO imutável e validado da requisição
│   └── Pacer.java                 #    Controle de ritmo/pausa (injetável e mockável nos testes)
├── domain/                        # 🧠 Núcleo de Domínio (Regras puras, zero I/O)
│   ├── SortOrder.java             #    Enum de direção (AZ / ZA)
│   ├── algorithm/                 #    [Pattern: Strategy + Registry]
│   │   ├── SortAlgorithm.java     #    Contrato dos algoritmos
│   │   ├── SortObserver.java      #    [Pattern: Observer] Notifica cada passo da ordenação
│   │   ├── SortAlgorithms.java    #    Registry central de algoritmos disponíveis
│   │   └── BubbleSort.java, SelectionSort.java, QuickSort.java
│   └── element/                   #    [Pattern: Strategy por tipo de dado]
│       ├── ElementKind.java, ElementKinds.java
│       └── NumberKind.java, CharKind.java
└── render/                        # 🖥️ Adaptador de Saída
    └── ConsoleRenderer.java       #    Implementa SortObserver desenhando barras de '*'
```

### 🧩 Extensibilidade (Open/Closed Principle)

Graças ao desacoplamento, evoluir o sistema não exige modificar o código existente:

* ➕ **Adicionar um novo Algoritmo:** Crie uma classe implementando `SortAlgorithm` e registre-a em `SortAlgorithms`. Nenhuma outra classe precisa ser alterada.
* ➕ **Suportar novos Tipos de Dados (ex: `Double`, `String`):** Implemente `ElementKind<T>` e adicione o mapeamento em `ElementKinds`.
* ➕ **Criar uma Interface Gráfica (Swing, JavaFX, Web):** Crie um novo adaptador de saída implementando `SortObserver` e injete-o no `Main`. O domínio permanece 100% intacto.

---

## 🧪 Testes Automatizados

O projeto conta com uma suíte de testes unitários e de integração garantindo a confiabilidade do sistema sem depender de `Thread.sleep` (graças à interface `Pacer`).

```bash
mvn test
```

**O que é validado:**
* ✅ Correção de todos os algoritmos (`Bubble`, `Selection`, `Quick`) em ordem crescente e decrescente.
* ✅ Casos de borda: listas vazias, listas com 1 único elemento e listas aleatórias.
* ✅ Validação rigorosa de parâmetros inválidos no `ArgumentParser`.
* ✅ Fluxo completo de ponta a ponta do `VisualizationService`.

---
<div align="center">
  Desenvolvido com ☕ Java e boas práticas de engenharia de software por <a href="https://github.com/Jaysantosxx">Jaysantosxx</a>.
</div>
