# Minecraft 2D - Beta 1.7.3

Um jogo Minecraft 2D baseado na versão Beta 1.7.3, desenvolvido em Java usando LWJGL.

## Características

- ✅ Blocos com texturas procedurais
- ✅ Geração de terreno procedural
- ✅ Sistema de física (gravidade, colisão)
- ✅ Modo criativo com todos os blocos disponíveis
- ✅ Inventário acessível com a tecla E
- ✅ Hotbar com seleção de slots (1-9)
- ✅ Debug screen (F3)
- ✅ Céu com gradiente azul
- ✅ Sistema de colocação e quebra de blocos

## Controles

- **A / D**: Andar para esquerda / direita
- **Espaço**: Pular
- **E**: Abrir/fechar inventário
- **F3**: Mostrar/ocultar tela de debug
- **1-9**: Selecionar slot da hotbar
- **Clique Esquerdo**: Quebrar bloco
- **Clique Direito**: Colocar bloco
- **ESC**: Sair do jogo

## Requisitos

- Java 17 ou superior
- Maven 3.6 ou superior
- Linux (nativos do LWJGL configurados para Linux)

## Compilação e Execução

### Compilar o projeto

```bash
mvn clean compile
```

### Executar o jogo

```bash
mvn exec:java -Dexec.mainClass="com.minecraft2d.Main"
```

### Criar JAR executável

```bash
mvn clean package
```

Depois execute:

```bash
java -jar target/minecraft2d-1.0.0.jar
```

## Estrutura do Projeto

```
src/main/java/com/minecraft2d/
├── Main.java           # Ponto de entrada
├── Game.java           # Loop principal do jogo
├── World.java          # Gerenciamento do mundo
├── Block.java          # Enumeração dos blocos
├── Player.java         # Lógica do jogador
├── Renderer.java       # Sistema de renderização
├── InputHandler.java   # Tratamento de input
├── Inventory.java      # Sistema de inventário
├── DebugScreen.java    # Tela de debug
└── TextureManager.java # Gerenciamento de texturas
```

## Notas sobre Execução no Navegador

Este projeto está configurado para rodar como aplicação desktop usando LWJGL. Para executar no navegador, seria necessário:

1. Usar TeaVM para compilar Java para WebAssembly/JavaScript
2. Ou usar JavaFX Web com um applet (tecnologia deprecated)
3. Ou converter o projeto para JavaScript/TypeScript

A implementação atual é otimizada para execução desktop, mas toda a lógica do jogo é independente da plataforma e pode ser adaptada.

## Blocos Disponíveis

- Grama (Grass)
- Terra (Dirt)
- Pedra (Stone)
- Pedregulho (Cobblestone)
- Madeira (Wood)
- Tábuas (Planks)
- Areia (Sand)
- Cascalho (Gravel)
- Bedrock
- Água (Water)
- Lava
- Vidro (Glass)
- Minérios: Carvão, Ferro, Ouro, Diamante

## Licença

Este projeto é um clone educacional não comercial do Minecraft.

