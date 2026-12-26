# ☕ Estudos em Java

> Repositório pessoal de estudos da linguagem Java, com exemplos e exercícios organizados por tema, dos fundamentos a NIO, serialização e coleções.

![Java](https://img.shields.io/badge/Java-25%2B-orange?style=flat-square&logo=openjdk)
![Status](https://img.shields.io/badge/Status-Em%20progresso-yellow?style=flat-square)

## Sobre

Material de estudo e consulta sobre Java, com exemplos práticos de cada tópico. As pastas usam prefixos de `A` a `Y` para acompanhar a ordem em que os assuntos foram estudados.

## Conteúdos

| Módulo | Tema |
|---|---|
| `AintroducaoBasica` | Tipos primitivos, operadores, condicionais, laços, arrays e matrizes |
| `AintroducaoClasses` | Primeiras classes: atributos, métodos e testes |
| `BintroducaoMetodos` | Métodos, parâmetros, retorno e exercícios |
| `CsobreCargaMetodos` | Sobrecarga de métodos |
| `Dconstrutores` | Construtores |
| `EblocosInicializacao` | Blocos de inicialização |
| `FmodificadorEstatico` | Modificador `static` |
| `Gassociacao` | Associação entre classes |
| `Hheranca` | Herança |
| `Isobrescrita` | Sobrescrita de métodos (`@Override`) |
| `JmodificadorFinal` | Modificador `final` |
| `Kenumeracao` | Enumerações |
| `LclassesAbstratas` | Classes abstratas |
| `Minterface` | Interfaces |
| `Npolimorfismo` | Polimorfismo e repositórios |
| `Oexception` | Exceções, exceções personalizadas, `finally` e `try-with-resources` |
| `Pwrapper` | Classes wrapper |
| `Qstring` | `String` e `StringBuilder` |
| `Rdatas` | Datas e horas (`LocalDate`, `Instant`, `Duration`, `Period`, `Zone` etc.) |
| `Sformatacao` | Formatação com `NumberFormat`, `DateFormat`, `DateTimeFormatter` e `Locale` |
| `TresourceBundle` | Internacionalização com `ResourceBundle` e arquivos `.properties` |
| `Uregex` | Expressões regulares com `Pattern`, `Matcher` e `Scanner` |
| `Vio` | I/O clássico: `File`, `FileReader`, `FileWriter`, `BufferedReader` e `BufferedWriter` |
| `Wnio` | NIO: `Path`, `Files`, atributos, `DirectoryStream`, `FileVisitor` e `ZipOutputStream` |
| `Xserializacao` | Serialização de objetos |
| `Ycolecoes` | Coleções, `equals`, ordenação e listas |

## Estrutura

```text
src/
├── com/brunodev/estudos/   # código-fonte organizado nos módulos A-Y
└── message*.properties     # mensagens usadas no módulo de ResourceBundle
```

Também há arquivos `.txt` de anotações e dados de apoio usados nos exemplos de I/O.

## Como executar

O projeto não usa Maven nem Gradle. Requisitos: **JDK 25+** e uma IDE, como o IntelliJ IDEA.

Para executar pela IDE, abra a pasta do projeto, marque `src` como source root e rode a classe com `main` desejada.

Pelo terminal, a partir da raiz:

```bash
javac -d out $(find src -name '*.java')
java -cp out com.brunodev.estudos.AintroducaoBasica.basico.OlaMundo
```

Para os módulos que leem arquivos, resources ou diretórios (`Vio`, `Wnio` e `TresourceBundle`), prefira executar pela IDE para manter o diretório de trabalho e o classpath corretos.

## Status

Em andamento. Conteúdos cursados: fundamentos, POO, exceções, datas, formatação, regex, I/O, NIO, serialização e coleções.
