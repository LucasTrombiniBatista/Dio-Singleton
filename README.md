# Singleton — três formas de implementar

Exercício do bootcamp **Java Básico da DIO** sobre o padrão de projeto Singleton: três implementações equivalentes do mesmo conceito, cada uma com uma estratégia diferente de inicialização.

| Classe | Estratégia | Quando o objeto nasce |
| --- | --- | --- |
| `SingletonEager` | instância criada na carga da classe | assim que a classe é usada |
| `SingletonLazy` | instância criada no primeiro `getInstancia()` | na primeira chamada |
| `SingletonLazyHolder` | classe interna estática (holder) | na primeira chamada, com garantia da JVM |

`SingletonLazyHolder` é a versão recomendada pela literatura: é lazy e é thread-safe sem `synchronized`, porque a JVM garante a inicialização atômica da classe interna.

O `Test` imprime o objeto duas vezes em cada caso para mostrar que a referência é sempre a mesma.

## Rodar

O projeto não tem build tool — só `src/` e o `.class` já compilado em `bin/`.

```bash
javac -d bin src/dio/*.java
java -cp bin dio.Test
```

Saída esperada: o mesmo endereço de objeto impresso duas vezes para cada implementação (`dio.SingletonEager@…` repetido, e assim por diante).

> Projeto de estudo. Código em `src/dio/`.
