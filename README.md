# ScreenMatch — Sistema de Catálogo de Filmes e Séries em Java

Sistema de catálogo de filmes, séries e episódios desenvolvido em Java com Programação Orientada a Objetos.

## Funcionalidades

- Avaliar títulos e calcular média de notas
- Exibir ficha técnica de filmes e séries
- Filtro de recomendações baseado em visualizações dos episódios
- Sistema de classificação via interface `Classificavel`

## Estrutura do projeto

```
src/
├── modelo/
│   ├── Titulo.java       # Classe base com nome, ano, duração, avaliações
│   ├── Filme.java        # Herda de Titulo, implementa Classificavel
│   ├── Serie.java        # Herda de Titulo, adiciona temporadas e episódios
│   └── Episodio.java     # Implementa Classificavel, vinculado a uma Serie
└── br/com/gui/screenmatch/calculos/
    ├── Classificavel.java      # Interface de classificação
    └── filtroRecomendacoes     # Filtro baseado em visualizações
```

## Conceitos praticados

- Herança (`Filme` e `Serie` estendem `Titulo`)
- Interface (`Classificavel` implementada por `Filme` e `Episodio`)
- Polimorfismo (sobrescrita de `getClassificacao()`)
- Encapsulamento (getters, setters e método `avalia()`)

## Como executar

**Pré-requisitos:** JDK instalado e IntelliJ IDEA (recomendado).

```bash
git clone https://github.com/Gu1Dantas/sistema-de-musicas-e-podcasts-em-java.git
```

Abra o projeto no IntelliJ IDEA e execute a classe `principal.java`.

## Tecnologias

- Java
- POO (Programação Orientada a Objetos)

---

Desenvolvido por [Guilherme Dantas](https://github.com/Gu1Dantas)
