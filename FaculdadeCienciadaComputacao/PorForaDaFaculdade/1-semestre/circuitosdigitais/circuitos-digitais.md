Disciplina de circuitos digitais 

## Materiais 

Livro base: Sistemas Digitais: Fundamentos e Aplicações -Floyd, Thomas L.

curso de circuitos digitais do professor Pedro Souza:   https://www.youtube.com/playlist?list=PLXyWBo_coJnMYO9Na3t-oYsc2X4kPJBWf

provas e exercícios da ufpr do curso de computação :https://www.inf.ufpr.br/fabiano/ci068/ 

meta de aprendizagem :

1cap a cada 2 dias  (fim em 19/11/2026 ) - **74p**

- sobre os problemas: 

básicos (B), complicados (C), análise de defeitos (T, de troubleshooting), novos (N), projeto
(D, de design) e HDL (H).


## 01 - Conceitos introdutórios

### 1.1 Introdução a 1s e 0s digitas

Todos os sistemas digitais trabalham com coisas em dois estaods
 **ligado ou desligado** sendo esses estados podendo ser representados por **0 ou 1**

Como podemos representar o sistema em apenas esses estados, chamamos eles de **dígitos binários ou bits (binary digit)**, em sistemas 
em que é preciso estar em estados intermediarios entre os dois se usa um conjunto de outras numerações que nos ajudam
a definir o estado do sistema, sendo esses estados chamados de **estados lógicos**

As representações eletricas depende da tecnologia do sistema, entretanto no geral
**0 representa baixa tensão(perto de 0V ) e 1 tensões mais altas** , sendo esses valores tratados como **níveis lógicos**

Para entender o momento de cada nível lógico para interações presentes e futuras no sistema, usamos um **diagrama de tempo**.

![img.png](img.png)


### 1.2 Sinais Digitais 

Todo sinal digital de um circuito tende a ter um momento de alteração onde
seu valor lógico se altera de alto pra baixo e vice versa, esse momento de transição dos estado é chamado de  **borda**,
sendo que quando é de alto pra baixo é chamado de **borda de descida** e o contrário de 
**borda de subida**

#### Estipulação de tempo (sinal periódico e não periodico)

Todos os circuitos digitais tendem a ter uma relação de tempo com os sinais (ligado ou desligado)
que pode ser recorrente ou não, quando recorrente ele é chamado de **sinal periodico** ou seja sempre ocorre em determinado 
tempo como por exemplo um poste de luz que liga e desliga em determinado horario.

![img_1.png](img_1.png)

Agora quando não recorrente esse sinal é denominado de **sinal não periódico**, um
exemplo disso é um sensor de porta de micro-ondas que funciona de maneira diferente sempre e não se tem um padrão 
próprio do circuito a menos que o usuário se crie um.

![img_2.png](img_2.png)

o sinal é passado por meio de ondas, essas ondas seja qual for(eletrica ou de radio) são retradas por periódos
sendo seu periodo a quantidade de tempo por ciclo (segundos/ciclos) e sua frequência como o numero de ciclos por tempo ou seja frequencia e periodo são recíprocos.

Em outras palavras a frequencia mostra quando ciclos completos cabem dentro de 1s ou mais tempo
enquanto o periodo e quanto tempo uma unica onda demora .

![img_4.png](img_4.png)

![img_3.png](img_3.png)

#### Ciclos de trabalho 

Além da frequência e do periodo, temos os ciclos de trabalho (Duty Cycle ) que mostra
em porcentagem quando do sistema está trabalhando  durante todo tempo. Vamos visualizar da seguinte forma.

Imagine que **1 ciclo completo** (o período total da onda) dura **10 segundos**:

##### Exemplo 1: Ciclo de Trabalho de 50% (Onda Quadrada Padrão)
*O sinal passa exatamente metade do tempo ligado e metade desligado.*
```text
Ligado (5s)     Desligado (5s)
  +-----+       +-----+        

  |     |       |     |        
--+     +-------+     +-------
```

##### Exemplo 2: Ciclo de Trabalho de 20%
*O sinal dá apenas um pulso rápido e passa a maior parte do tempo desligado.*
```text
Lig (2s)   Desligado (8s)
  +-+      +-+                 

  | |      | |                 
--+ +------+ +------
```

##### Exemplo 3: Ciclo de Trabalho de 80%
*O sinal passa quase o tempo todo ligado, com apenas breves piscadas desligado.*
```text
Ligado (8s)       Desl (2s)
  +-------+       +-------+    

  |       |       |       |    
--+       +-------+       +-------
```

---

##### 🧮 Fórmula Matemática

A conta para descobrir a porcentagem do ciclo de trabalho é:

$$\text{Ciclo de Trabalho (\%)} = \left( \frac{\text{Tempo Ligado}}{\text{Tempo Total do Período}} \right) \times 100$$

---

#### transições 

as medidas das bordas ou seja a transição entre baixo e alto acontece quando  são tiradas do ponto 50% da forma da onda.

![img_5.png](img_5.png)

#### Limites e eventos 

Sempre que um sistema tiver apenas dois estados, essa ato mudar e chamado de **evento**,
sendo que determinados circuitos só respondem quando tem determinados níveis lógicos, pra esses
sistemas chamamos eles de **sensíveis a nível**.Quando eles respondem a bordas de subida ou de descida são chamado de **sensíveis a borda**

### 1.3 CIRCUITOS LÓGICOS E TECNOLOGIA ENVOLVIDA

Os circuitos digitais respondem a uma entrada que por sua vez contém a lógica do circuito, cada circuito recebe uma conjunto de regras
e por isso são chamados de **circuitos lógicos**

Existem vários tipos de circuitos lógicos que vai ser explicado separadamente.

#### Circuitos digitais integrados(CIs)

são circuitos que integrados a outros que são altamente sofisticados e feito sobe medida pra uma aplicação.
Os circuitos digitas são os **CMOS  que siginifica  metal-óxido-semicondutor complementar** (do inglês, complementary metal-oxide semiconductor),
além disso a melhor familia lógica usada hoje em dia são os **TTL ou lógica de transistor-transistor** (do inglês, transistor-transistorlogic)

### 1.4 Representações númericas 

Existem dois modos de representação de valores em quantidades em circuitos, **o analógico e o digital** .

#### Representação analógicas 

Nos sistemas analógicos elétricos a  quantidade física medida ou processada é convertida em uma tensão ou corrente proporcional(sinal elétrico), sendo
representado por um indicador proporcional continuamente variável.

#### Representação digital 

Nos sistemas digitais as quantidades são representados por símbolos chamados digitos .
ou seja a maior diferença é:

````
Analógica = contíniua
Digital = discreta (passo a passo) 
````

A representação digital é o resultado da atribuição de
um número de precisão limitada a uma quantidade continuamente variável


### 1.5 SISTEMAS ANALÓGICOS E DIGITAIS

Um sistema digital é uma combinação de dispositivos que fornece  quantidades fisicas em formato digital ou seja com valores 
discretos(passo a passo) e um sistema analofico contem dispositivos que manipulam a quantidade fisica representada  na foram analogica.


#### Vantagem de técnicas digitais 


1) são faceis de projetar
2) o armazenamento de informação é fácil
3) e mais fácil manter a precisão e exatidão em todo o sistema
4) As operações podem ser programadas
5) os circuitos digitais são menos afetados por ruido
6) Mais circuitos digitais podem ser fabricados em chips 

#### Desvantagem de técnicas digitais 

1) O processamento de analogico pra digital sempre vai apresentar erros 
2) Processar sinais leva tempo 

Para obter vantagens das técnicas digitais ao lidarmos com entradas e
saídas analógicas, devemos seguir quatro passos:
1. Converter a variável física em um sinal elétrico (analógico).
2. Converter os sinais elétricos(analógicos) para o formato digital.
3. Realizar o processamento (operação) da informação digital.
4. Converter as saídas digitais de volta ao formato analógico (o formato
   do mundo real).

Pra realizar esse metodo é necessário  esse tipo de técnica e o  **conversor analógico-digital (ADC — do inglês, analog-to-
-digital converter).** e um **conversor digital-analógico (DAC — do inglês, digital-to-analog converter).** 

### 1.6 SISTEMAS DE NUMERAÇÃO DIGITAL

Pra lidar com sinais digitais usamos três sistemas de númeração, **binário, decimal e hexadecimal.**

Dentro desses sistemas tempos o  **MSD -dígito mais significativo(do
inglês, most significant digit)** E O **LSD -dígito menos significativo(do inglês, least significant digit))** que servem como parâmetros de mínimos e máximos de um número.

#### Sistema decimal

composto por 10 numerais: 0,1,2,3,4,5,6,7,8,9 por conta disso também é chamado de sistema de base 10, sendo a posição 
do número responsável pelo seu valor ou seja é um sistema posicional de certo modo.

![img_6.png](img_6.png)

seu contador é de forma continua ou seja ele se move por cada número até não poder ter mais disponivel naquela casa e assim ter que adicionar mais 
uma nova casa 

#### Sistema Binário 

composto por 2 numerais : 0 ou 1 ele assim como o decimal tem seu valor posicional e podendo ser convertido pra decimal ou hexadecimal. Nesse sistema 
diferente do sistema decimal a posição a esqueda são potência de 2 com espoente positivo e a posição inical com espoente zero.

![img_7.png](img_7.png)

sendo o maior número que um conjunto de um byte pode conter é 255(10)

#### Contagem  em binario 

macete: 

1. não zero: 0
2. Adicione um: 1 (O dígito chegou ao limite!)
3. Zere à direita e "vai um" para a esquerda: 10 (Este é o número 2)
4. Adicione um na direita: 11 (Este é o número 3. Ambas as casas estão no limite!)
5. Zere tudo e adicione uma nova casa à esquerda: 100 (Este é o número 4)

• Decimal 0 = Binário0

• Decimal 1 = Binário1

• Decimal 2 = Binário10

• Decimal 3 = Binário11

• Decimal 4 = Binário100

• Decimal 5 = Binário101

• Decimal 6 = Binário110

• Decimal 7 = Binário111

• Decimal 8 = Binário1000

• Decimal 9 = Binário1001

• Decimal 10 = Binário1010

![img_10.png](img_10.png)

#### Calculo de conversão entre binário e decimal

1) de binario pra decimal 

**1.1) multiplicação de dígitos (soma dos pesos)** 

Multiplique cada dígito do número binário pela potência de 2 correspondente à sua posição, da direita para a esquerda (começando em 2⁰), e somando os resultados:

• Exemplo: Conversor 1101 para decimal

• (1 × 2³) + (1 × 2²) + (0 × 2¹) + (1 × 2⁰)

• 8 + 0 + 2 + 1 = 11 (decimal)

**1.2) Regra do dobro e soma**

1. Comece com o primeiro dígito à esquerda (que sempre é 1 em números binários válidos).
2. Multiplique o total anterior por 2 e some o dígito atual .
3. Repita o processo até o último dígito à direita.

Exemplo: Conversor\(1011_{2}\)

• Começa com o primeiro bit: 1
• Próximo bit (0):((1 * 2) + 0 = 2
• Próximo bit (1):((2 * 2) + 1 = 5
• Próximo bit (1):((5 * 2) + 1 = 11{10}

2) decimal pra binário

**2.1) dividi por dois** 

Divida o número decimal sucessivamente por 2. Anote os restos de cada divisão (0 ou 1). O resultado binário é formado pelos restos lidos do último para o primeiro (de baixo para cima).
• Exemplo: Converter 25 para binário

• 25 ÷ 2 = 12 com resto 1

• 12 ÷ 2 = 6 com resto 0

• 6 ÷ 2 = 3 com resto 0

• 3 ÷ 2 = 1 com resto 1

• 1 ÷ 2 = 0 com resto 1

• Lendo os restos de baixo para cima: 11001

Faixa de contagem 

Usando N bits, pode-se representar números decimais na faixa de 0 a
2^n - 1, em um total de 2^n números diferentes.

#### Notação em bases númericas 

pra cada número que for feito o cálculo e importante colocar o número embaixo dele pra representar e não confundir a qual sistema ele pertence.

![img_9.png](img_9.png)

### 1.7 REPRESENTAÇÃO DE SINAIS COM QUANTIDADES NUMÉRICAS

Um sinal análogico é representado em binário em sistemas digitais.

### 1.8  TRANSMISSÕES PARALELA E SERIAL
 
OS bits são transmitidos por duas formas, de formma unica com os bits sendo transmitidos em série (transimissão serial) e de forma compartilhada
com os bits sendo transmitidos simultamnemeamente por várias linhas. 

![img_11.png](img_11.png)


em transmissão paralela a velocidade do circuito é maior em contrapartida a sua complexidade maior e em transmissão serial o contrário.

### 1.9 MEMÓRIA

**A mémoria é a propriedade de retenção da resposta a uma entrada momentânea.** Nos dispositivos e circuitos ela serve como armazenamento temporário ou 
permanente de números binários, podendo alatera a informação contida. 

![img_12.png](img_12.png)

### 1.10  COMPUTADORES DIGITAIS 

um computador é um sistema de hardware que realiza operações aritméticas, manipula dados (normalmente na forma binária) e toma decisões.

Um programa é um conjunto de instruções que um computador recebe pra relaizar uma determinada ação.

#### Principais partes de um computador 

1) unidade de entrada: onde as instruções e dados sõa passados para o computador 
2) Unidade de mémoria : onde armazena as instruções e dados recebidos 
3) Unidade de controle : unidade responsável pela busca de instruções na unidade de mémoria e as interpreta.
4) Unidade lógica/aritemética(CPU) :Todos os cálculos aritimeticos e decisões são realizados por essa unidade (obs: pode ser envidados pra unidade de mémoria )
5) Unidade de sáida: Apresenta os dados da mémoria ou de outra forma e exibe ao operador (ou processa)

As unidades lógicas são consideradas uma **unidade central de processamento CPU (do inglês, central processing unit)** contendo circuito de busca e decodificação(interpretação)
de intruções e controle e realização de operações determinadas pelas instruções.

![img_13.png](img_13.png)


#### Tipos de computadores 

Vamos definir os tipos de conputadores porém tem várias nomeclaturas e quantidades diferentes que podem ser resumidas nas cinco partes anteriore.

outas questões: 

microprocessadores = CPU integradas em um chip bastante pequeno

microcomputadores =  microprocessadores integrados a circuitos de mémoria, entrada e sáida.

microcomputador =  microcomputadores feitos para um sistema ou tarefa específicas

1) computadores de ponta : Os computadores de ponta são sistemas muito poderosos capazes de lidar com muitas tarefas e produzir resultados muito rapidamente.
outros nomes conhecidos são supercomputadores, clusters, servidores e mainframes, geralmente composto de vários computadores trabalhando junto.

2) Computadores pessoais:  um computador geral que pode ser usados pra várias aplicações por uma pessoa individualmente. 

3) computadores embarcados:Um computador embarcado é um computador comum (com processador, memória e entradas), mas com duas regras muito claras :

1. Ele fica "escondido" (embarcado) dentro de um produto maior. Ele não parece um computador com teclado, mouse e monitor. Ele é apenas uma placa verde com chips parafusados ​​dentro do aparelho.
2. Ele só sabe fazer uma única tarefa. Ele nasce, vive e morre fazendo apenas a função do objeto onde foi colocado.

ex: microondas

<img src="mapa%20mental%20cap1%20-circuitos%20digitais.jfif" width="100%">

## 02 - SISTEMAS DE NUMERAÇÃO E CÓDIGOS

### 2.3  SISTEMA DE NUMERAÇÃO HEXADECIMAL

Sistema de 16 digitos que vai de 0,1,2,3,4,5,6,7,8,9,A,B,C,D,E,F


![img_14.png](img_14.png)]


#### Conversõo de hexa em decimal


1) por valor relativo vs valor do peso somandos

![img_16.png](img_16.png)


#### Conversão de decimal em hexa

1) dividindo por 16 

![img_17.png](img_17.png)


#### Conversão de hexa em binário 

1) agrupamento de 4 bits

![img_18.png](img_18.png)


#### Conversão de binário em hexa

1) agrupamento de bits 

![img_19.png](img_19.png)

#### Contagem em hexadecimal

Acrescenta conforme sua posição no sistema

(a) 38, 39,3A, 3B, 3C, 3D, 3E, 3F, 40, 41, 42

#### Vantagens do sistemas hexadecimais 

1) trabalho de vários bits 
2) mais maneiras de contagemns 


### 2.4 Código BCD 

O conjunto de grupos de letras ou/e palavras representadas por simbolos é denominado **código**, como por exemplo o código morse (varios pontos e traços),
quando um decimal é representado por seu binário correspondente, chamamos de **códificação em binário puro**.


#### Binary-coded decimal (Codificação binária decimal)

é uma classe de codificações binárias de números decimais onde cada dígito é representado por um número fixo de bits, geralmente quatro ou oito.

Exemplo:

![img_20.png](img_20.png)

O código BCD não utiliza os números(1010, 1011, 1100, 1101,1110 e 1111) ou seja são usado apenas 10 dos 16 possíveis e caso um apareça é indicação de algum erro na 
conversão.

BCD ≠ coversão decimal - binário 

![img_21.png](img_21.png)

BCD = 12 bits , mais fácil de conversão mais usa mais bits 

binário = 8 bits , maior dificuldade de conversõa e usa menos bits 

### 2.5  Código Gray (binário refletido) 

é um sistema de numeração binário onde dois números sucessivos mudam em apenas um bit. Para converter o binário pra gray  se faz os seguintes passos: 

1) repita o bit mais significativo -MSB
2) Compare o MSB com o próximo dígito (se for = entao g1 = 0 se for diferente g1 = 1)
3) depois faz o mesmo com o proximo digito 

exemplo : 111 (b)
 
1) 1  - o  mesmo do binário
2) 0  - os digitos são iguais 1 e 1
3) 0 - os digitos são iguais 1 e 1 

A aplicação mais comum desse código é pra  nos codificadores de posição de eixo.


#### codificador de quadratura

codificador de quadratura (codificador de quadratura) é um tipo de sensor incremental (rotativo ou linear) que gera dois sinais de saída em formato de trem de pulsos, chamados Canal A e Canal B .
Esses são é aplicação mais comundo do código gray, a medida que o eixo gira ele produz uma sequência de código gray.

### 2.6 Relações entre as representações númericas 

![img_22.png](img_22.png)

### 2.7 BYTE, NIBBLE E PALAVRA

1) Bytes =  conjuntos de 8 bits

2) Nibbles  =  conjunto de 4 bits 

3) Palavra/words  =  unidade  de informação 
(tamanho da palavra depende de seu caminho de dados que utiliza a informação, podendo ser definidos como o número de bits da palavra binária )

### 2.8 Códigos Alfanuméricos 

Um código alfanumérico é o conjunto de  caracteres numericos, letras, simbolos e etc traduzidos pra bits(linguagem de máquina)

#### ASCII  -American Standard Code for Information Interchange 

O Código Padrão Norte-americano para troca de informações é o principal código alfanúmericos 
utlizado, contendo 7 bits tem 128 representações codificadas. Seu principal uso é transferência de informações entre um computador e dispositivos externos.

### 2.9 MÉTODO DE PARIDADE PARA DETECÇÃO DE ERROS

Sistemas digitais pode ter erros entre as transmissões de bits entre o trasmissor e o recepetor, como por exemplo ruídos elétricos.
Afim de  resolver esse problema vários sistemas contém métodos de detecção de erros.

####  Bit de paridade

Consiste em um it extra anexado ao conjunto de bits do código a ser transferido de uma localidade para outra.

Exitem dois metódos desse bit a ser usado:

1) Bit de paridade Par 

o código deve ter uam quantidade par de 1 

ex: 1000011 ->  11000011 (adiciona 1 no começo agora tem 4 bits 1 )

2) Bit de paridade impar 

o código deve ter uam quantidade impar de 1 

ex: 1000001 -> 11000001

Existem vários métodos de detecção e correÇão de erros que ajudam na trasnmissão de bits 


![img_24.png](img_24.png)


## Cap 3  - Descrição dos circuitos lógicos 

O modo como se toma decisões lógica com base em circunstâncias verdadeiras ou falsas é chamado de **lógica booleana** em 
homenagem a seu criador, e o sistema  que emprega símbolos  e operadores para descrever essas decisões é chamado de **algébra booleana**.

Essas espressões servem pra descrever a relação entre sáida e entradas de circuitos lógicos, sendo as vezes chamado de síntese de circuitos lógicos.


### 3.1 CONSTANTES E VARIÁVEIS BOOLEANAS

A álgebra booleana tem três operações básicas  [OR(OU), AND (E), NOT(NÃO)] sendo essas denominadas **operações lógicas**

**Uma constante booleana** é um ponto do circuito onde o nivel lógico nunca muda. níveis lógicos altos geralmente podem ser chaamdos de VCC e baixos de GND.

### 3.2 TABELAS-VERDADE

Uma **tabela-verdade** é um método para descrever como a sáida de um circuito lógico depende dos níveis lógicos presentes na entradas do circuito.
a quantidade de linhas segue a proporção 2N sendo n o número de entradas, por exemplo uma tabela com 3 entradas tera 8 linhas.


### 3.3 OPERAÇÃO OR COM PORTA OR

Um exemplo simples da operação or é a lãmpada de um forno - a lampãda deve ligar quando acende(A) o forno OU abre a porta do forno(B).

Sua expressão booleanda é: 

````
X = A + B 
````
porta e tabela-verdade OR 

![img_25.png](img_25.png)

resumo :

![img_26.png](img_26.png)


### 3.4 OPERAÇÃO AND COM PORTA AND

Um exemplo da operação AND é uma secadora de roupa - ela opera apenas se o temporizador estiver acima de zero(A)  E com a porta fechada(B)

sua expressão boolena é : 

````
X + A . B 
````
porta e tabela verdade and 

![img_27.png](img_27.png)

resumo: 

![img_28.png](img_28.png)

### 3.5 OPERAÇÃO NOT

A operação not é diferente pois pode ser realiza com apenas uma entrada, com sua expressão representada por X= A' ou com qualquer simbolo (em lógica boolena geralmente é representado por um traçao em cima do A ).

Sua operação também é conhecida por inversão ou complemento

porta, tabela verdade e amostra de ondas NOT

![img_29.png](img_29.png)

### 3.6 DESCRIÇÃO DOS CIRCUITOS LÓGICOS ALGEBRICAMENTE

Qualquer circuito lógico, independentemente de sua complexidade, pode ser descrito usando-se as três operações booleanas básicas, porque as portas OR, AND e circuito NOT são os blocos fundamentais dos sistemas
digitais.

![img_30.png](img_30.png)

### Precedência de operador

Ficou esclarecido que as portas AND tem preferência, a menos que aja uso de parênteses

### Inversores em circuitos

Sempre que um INVERSOR estiver presente em um circuito lógico, a
expressão para a saída do INVERSOR será igual à expressão de entrada
com uma barra sobre ela.

![img_31.png](img_31.png)


### 3.7 Avaliação das sáidas dos circuitos lógicos 

Pra descobrir seu valor lógico se considere uma das possíbilidades da entrada e use esses valores trocados em sua expressão booleana.

ex; 

![img_32.png](img_32.png)

As regras gerais são: 

![img_33.png](img_33.png)

### Analise com o uso de tabela

A tabela verdade é o melhor método de análise completa de todas as possibilidades dos circuitos

Ex: 

![img_34.png](img_34.png)

### 3.8!IMPLEMENTAÇÃO DE CIRCUITOS A PARTIR DE EXPRESSÕES BOOLEANAS

A regra básica e fazer de traz pra frente ou seja pegue o resultado final da expressão e depois vai regredindo.

ex:  = CA + BC + ABC.

### 3.9 Portas NOR e Portas NAND

Essas portas são combinações das operações básicas de AND, OR e NOT


#### Porta NOR 

Uma porta NOR é o mesmo que uma porta OR porém com um inversor na saída, sua
expressão pode ser representada da seguinte forma.

![img_36.png](img_36.png)

sua tabela verdade e o completo oposto da tabela verdade da OR

![img_37.png](img_37.png)


#### Porta NAND 

Uma porta NAND é o mesmo que uma porta AND porém com um inversor na sáida,
sua expressão pode ser representada da seguinte forma:

![img_38.png](img_38.png)


sua tabela verdade e o completo oposto da tabela verdade da AND

![img_39.png](img_39.png)


### 3.9 Teoremas Booleanos

1) Operação AND com variável 0 = 0
2) Operação AND com variável X = X
3) Operação AND com uma variável X = X
4) Operação AND com variável X e inverso de X = 0
5) Operação OR com variável 0 = X
6) Operação OR com variável 1 = 1
7) Operação OR com variável x em todas = X
8) Operação OR com variável X e inverso de X = 1

#### Teoremas com mais de uma variável

- Leis comutativas(a ordem dos fatores não altera o produto)

(9) x + y = y + x

(10) x-y = y-x

- Leis associativas (é possível agrupar varíaveis em expressões AND ou OR )

(11) x+(y + z) = (x + y) + z = x + p + z

(12) x(yz) = (xy)z = xyz


































































































































































































































































































































