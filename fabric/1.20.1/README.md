<div align="center">

<img src="src/main/resources/assets/nationalityflags/textures/logo.png" alt="Logo de Nationality Flags" width="120">

<h1>Nationality Flags</h1>
<p>Escolha bandeiras e exiba sua seleção ao lado do nome no jogo.</p>
<p><strong>Minecraft 1.20.1 · Fabric · Java 17</strong></p>

</div>

## Instalação

Coloque `nationalityflags-fabric-1201-2.8.0.jar` e a [Fabric API](https://modrinth.com/mod/fabric-api/versions?g=1.20.1) para Minecraft 1.20.1 (0.92.7 ou mais recente) na pasta `mods/` do cliente e do servidor. Use Fabric Loader 0.16.14 ou mais recente. O mod foi compilado e testado com Fabric Loader 0.20.1 e Fabric API 0.92.12+1.20.1.

## Uso

1. Pressione **M** para abrir o seletor. O atalho pode ser alterado nos controles do jogo.
2. Clique em uma bandeira para selecioná-la e clique novamente para desmarcá-la. As setas alternam entre as duas páginas.
3. A bandeira aparece na lista **Tab**, acima do personagem e antes do nome nas mensagens do chat para os jogadores com o mod instalado. Com várias bandeiras selecionadas, a exibição alterna a cada **40 ticks**, cerca de dois segundos a 20 TPS.

Use `/flhelp` para consultar o atalho. A seleção fica salva nos dados do jogador no servidor. Ao entrar, o mod converte as tags antigas de bandeiras que encontrar nos dados do jogador.

A integração opcional com Hidden Names do mod original ficou de fora deste port. A versão pública de Hidden Names para Minecraft 1.20.1 usa Forge.

## Compilar

Use JDK 21 para executar o Gradle e tenha JDK 17 instalado para compilar o mod.

```sh
./gradlew build
```

O JAR de instalação é gerado em `build/libs/nationalityflags-fabric-1201-2.8.0.jar`.

## Créditos

Mod original por [Arthou](https://github.com/arthoou).
