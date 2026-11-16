<div align="center">

<img src="src/main/resources/logo.png" alt="Logo de Nationality Flags" width="120">

<h1>Nationality Flags</h1>
<p>Escolha bandeiras e exiba sua seleção ao lado do nome no jogo.</p>
<p><strong>Minecraft 1.20.1 · Forge · Java 17</strong></p>

</div>

[Instalação](#instalação) · [Uso](#uso) · [Como funciona](#como-funciona) · [Créditos](#créditos)

## Instalação

Coloque o JAR `build/libs/nationality-flags 2.7.jar` na pasta `mods/` do cliente e do servidor.

| Minecraft | Loader | Java | Versão do mod |
| --- | --- | --- | --- |
| 1.20.1 | Forge 47.4.10 | 17 | 2.6 |

## Uso

1. Pressione **M** para abrir o seletor de bandeiras. O atalho pode ser alterado nos controles do jogo.
2. Clique em uma bandeira para selecioná-la. Clique novamente para desmarcá-la.
3. Use as setas para ver a outra página. Se você escolher várias, a bandeira exibida alterna a cada **40 ticks**, cerca de dois segundos a 20 TPS.

## Como funciona

O servidor guarda a seleção no jogador e a sincroniza com os clientes. A bandeira faz parte da apresentação do nome na lista **Tab** e acima do personagem. A seleção é visual e feita pelo próprio jogador. Use `/flhelp` para abrir a ajuda de operador (nível 4).

A variante Forge usa telas e procedimentos do projeto MCreator. O arquivo [hud_preview.png](hud_preview.png) ilustra a apresentação.

## Créditos

Desenvolvimento e adaptação por [Arthou](https://github.com/arthoou). A base do projeto usa o MCreator.

## Compilar

```bash
java -classpath gradle/wrapper/gradle-wrapper.jar org.gradle.wrapper.GradleWrapperMain build
```

O projeto usa o Gradle Wrapper. A configuração usa o nome de artefato `modid` no Gradle. O JAR de distribuição aparece como `nationality-flags 2.7.jar`. O metadado desse JAR registra a versão 2.6.
