<div align="center">

<img src="src/main/resources/assets/nationalityflags/textures/logo.png" alt="Logo de Nationality Flags" width="120">

<h1>Nationality Flags</h1>
<p>Escolha bandeiras e exiba sua seleção ao lado do nome no jogo.</p>
<p><strong>Minecraft 1.21.1 · NeoForge · Java 21</strong></p>

</div>

[Instalação](#instalação) · [Uso](#uso) · [Como funciona](#como-funciona) · [Créditos](#créditos)

## Instalação

Coloque o JAR `build/libs/nationalityflags-neoforge-1211-2.8.0.jar` na pasta `mods/` do cliente e do servidor.

| Minecraft | Loader | Java | Versão do mod |
| --- | --- | --- | --- |
| 1.21.1 | NeoForge 21.1.228 | 21 | 2.8.0 |

## Uso

1. Pressione **M** para abrir o seletor de bandeiras. O atalho pode ser alterado nos controles do jogo.
2. Clique em uma bandeira para selecioná-la. Clique novamente para desmarcá-la.
3. Use as setas para ver a outra página. Se você escolher várias, a bandeira exibida alterna a cada **40 ticks**, cerca de dois segundos a 20 TPS.

## Como funciona

O servidor guarda a seleção no jogador e a sincroniza com os clientes. A bandeira faz parte da apresentação do nome na lista **Tab** e acima do personagem. A seleção é visual e feita pelo próprio jogador. Use `/flhelp` para abrir a ajuda.

A variante NeoForge usa um seletor próprio de duas páginas e tem integração opcional com **Hidden Names** na decoração de nomes.

## Créditos

Desenvolvimento e adaptação por [Arthou](https://github.com/arthoou). A ponte de nomes usa os dados do mod Hidden Names quando ele está instalado.

## Compilar

```bash
java -classpath gradle/wrapper/gradle-wrapper.jar org.gradle.wrapper.GradleWrapperMain build
```

A saída de distribuição aparece no caminho indicado em **Instalação**.
