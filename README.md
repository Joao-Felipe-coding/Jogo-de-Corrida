# Integrantes: Gabriel Bertolini, Gustavo Barez, João Felipe, Vinicius Ballestero, Vinicius Cerconi

## Jogo de Corrida – Java (POO)

Pequeno jogo de corrida em console com 6 classes principais modelando carros, pista e lógica do jogo. O usuário escolhe um tipo de carro e compete com 3 adversários até alguém cruzar o comprimento total da pista.

## Como funciona

- Escolha do jogador: ao iniciar, o usuário digita 1, 2 ou 3 para escolher o tipo de carro.
	- 1: Carro Esportivo
	- 2: Carro de Corrida
	- 3: Carro de Rua
- Adversários: são criados 3 rivais (um de cada tipo) com velocidades máximas próprias.
- Pista: comprimento fixo (por padrão 5000m) e posição acumulada por carro.
- Loop da corrida: a cada “tick” (1s), o jogo atualiza a distância percorrida por cada carro usando uma fração aleatória da velocidade máxima, imprime o status e verifica se alguém terminou.
- Fim: quando a posição de um carro atingir/exceder o comprimento da pista, ele é declarado vencedor.

## Classes (6 principais)

- `br.edu.unicesumar.classes.Carro`: classe base com nome, velocidade máxima, aceleração simples, turbo e exibição de info.
- `br.edu.unicesumar.classes.CarroEsportivo`: especializa `Carro`, turbo esportivo e info específica.
- `br.edu.unicesumar.classes.CarroCorrida`: especializa `Carro`, turbo de corrida e opção de nitro.
- `br.edu.unicesumar.classes.CarroRua`: especializa `Carro`, turbo básico e modo econômico.
- `br.edu.unicesumar.classes.Pista`: guarda nome, comprimento e posições dos carros; atualiza e consulta posições.
- `br.edu.unicesumar.classes.JogoCorrida`: orquestra seleção do carro, criação de rivais, loop e verificação de vencedor.

Obs.: A classe `App` (raiz de `src/`) contém o método `main` e faz a interface simples de console.

## Como executar

Pelo VS Code:

- Abra o projeto e use “Run > Run Without Debugging” na classe `App` ou o atalho/ícone de executar.
- Quando solicitado, digite 1, 2 ou 3 e pressione Enter.

Via terminal (bash no Windows):

```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin App
```

Depois, informe a opção do carro (1/2/3) no console.

## Estrutura de pastas

- `src/`: código-fonte Java
- `lib/`: dependências (se houver)
- `bin/`: arquivos compilados `.class`

## Requisitos

- Java JDK 17+ (funciona com versões mais novas também)

## Dicas

- O console imprime o status a cada segundo com a distância acumulada de cada carro.
- Emojis podem aparecer dependendo do terminal; se não aparecerem, é só estético.
