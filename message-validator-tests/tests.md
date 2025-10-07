# Casos de Teste – Message Validator

## 1. Objetivo
Validar o comportamento da função `isValid(String message)` conforme as regras do kata.

## 2. Técnicas de teste aplicadas
- **Property-Based Testing (jqwik):**
  - Geração automática de entradas válidas e inválidas.
  - Exploração de cenários não previstos manualmente.
- **Contract-Based Testing:**
  - Definição de pré-condições e pós-condições formais.
  - Garantia de conformidade entre especificação e código.

## 3. Casos testados manualmente (Contratos)
| ID | Entrada           | Esperado | Descrição |
|----|-------------------|-----------|------------|
| C1 | "Hello9"          | true      | Mensagem válida |
| C2 | "hello9"          | false     | Letra inicial minúscula |
| C3 | "Hello"           | false     | Não termina com número |
| C4 | "Hello 9"         | false     | Contém espaço |
| C5 | "Hi@7"            | false     | Contém caractere especial |

## 4. Casos gerados automaticamente (Propriedades)
As propriedades garantem:
- Toda mensagem válida segue o padrão `[A-Z][a-zA-Z0-9]*[0-9]`.
- Toda mensagem inválida viola pelo menos uma dessas condições.
