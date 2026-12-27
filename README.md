# Desafio: Componentes e injeção de dependência

Desafio do curso Java Spring Professional, da [DevSuperior](https://devsuperior.com.br).

O programa calcula o valor total de um pedido: aplica o desconto ao valor básico e soma o frete.

| Valor básico (sem desconto) | Frete |
| --- | --- |
| Abaixo de R$ 100.00 | R$ 20.00 |
| De R$ 100.00 até R$ 200.00 (exclusive) | R$ 12.00 |
| R$ 200.00 ou mais | Grátis |

O cálculo é dividido em dois componentes: `OrderService` cuida do pedido e depende de `ShippingService`, que cuida do frete.

## Como executar

Requisito: Java 21 ou superior.

```bash
./mvnw spring-boot:run
```

Saída com os três exemplos do enunciado:

```
Pedido código 1034
Valor total: R$ 132.00
Pedido código 2282
Valor total: R$ 720.00
Pedido código 1309
Valor total: R$ 115.90
```
