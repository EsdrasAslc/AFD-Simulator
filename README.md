# AFD Validator

Simulador de **Autômato Finito Determinístico (AFD)** desenvolvido em Java para a disciplina de Teoria da Computação.

---

## 📋 Sobre

O usuário define via terminal todos os componentes do autômato — estados, alfabeto, estado inicial, estados finais e função de transição — e o sistema valida cada entrada e processa palavras para verificar se são aceitas ou rejeitadas.

---

## 🗂️ Estrutura de Classes

| Classe | Responsabilidade |
|---|---|
| `AFD` | Classe principal, orquestra todos os componentes |
| `Estados` | Gerencia o conjunto de estados, inicial e finais |
| `Alfabeto` | Armazena e valida os símbolos do alfabeto |
| `Transicoes` | Coleção de transições com busca por estado + símbolo |
| `Transicao` | Representa uma única transição (estado, letra → estado) |
| `Teste` | Ponto de entrada, coleta as entradas do usuário |

---

## ✅ Validações

- Estado inicial deve pertencer ao conjunto de estados
- Estados finais devem pertencer ao conjunto de estados
- Não são permitidos estados ou letras duplicadas
- Durante a montagem da função δ, repete a pergunta até receber um estado válido

---

## ▶️ Exemplo de uso

```
Defina os estados: q0 q1 q2
Defina o alfabeto: 0 1
Defina o estado inicial: q0
Defina os estados finais: q2

No estado q0, ao consumir 0, irá para: q1
No estado q0, ao consumir 1, irá para: q0
...

Gramática: { {q0, q1, q2} , {0, 1} , {(q0,0)->q1, ...} , q0 , {q2} }
```

---

## 🛠️ Como executar

```bash
# Compilar
javac -d bin src/Automato/*.java

# Executar
java -cp bin Automato.Teste
```

---

## 📚 Disciplina

Compiladores - Engenharia da computação
