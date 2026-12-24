# BlockTech

Mod Fabric para Minecraft Java 1.21.1, compilado com Java 21.

## Conteúdo

O catálogo criativo mantém os IDs existentes dos aparelhos: computador, televisão, painel doméstico, mapeador de casa, roteador, lâmpada, alto-falante, câmeras, sensores, impressora, geladeira, fogão, lavadora, bebedouro e robô agrícola.

## Manutenção do computador (primeira implementação funcional)

1. Coloque um bloco **Computador** no mundo.
2. Use o computador normalmente para desgastar o componente **Teclado** em 2 pontos por uso.
3. Agache e interaja com o bloco para abrir a bancada.
4. No centro, arraste o modelo 3D para girá-lo. Toque/clique nas regiões realçadas da tela, gabinete, suporte ou teclado para selecionar o componente; também é possível usar a lista à esquerda.
5. Consulte estado, durabilidade e nível. **Reparar** restaura a durabilidade a 100%; **Melhorar** aumenta o nível até 5.
6. O estado é gravado em `config/blocktech/maintenance.json`, separado por dimensão e posição do bloco.

A tela utiliza o modelo de item registrado para o próprio aparelho. A seleção no preview é feita por regiões de interação sobre a representação 3D (não por raycast de malha individual). O catálogo já separa dados de componentes da interface.

### Limitações reais

- Persistência da manutenção é local ao cliente. Ainda não há sincronização multiplayer/server-side.
- Reparar e melhorar alteram os dados locais do componente, mas ainda não consomem materiais do inventário.
- A prova completa com seleção no preview, desgaste, reparo, melhoria e salvamento é o computador. Outros dispositivos abrem a bancada e permitem selecionar componentes pela lista; seus sistemas específicos não foram implementados.
- Não foi possível iniciar o Minecraft nem validar renderização em Battly/Android neste ambiente. A verificação automatizada cobre compilação, referências dos recursos e presença dos recursos no JAR; a validação visual final ainda deve ser feita no jogo.

## Recursos e créditos

Os modelos de computador e televisão usam texturas vanilla do Minecraft para gabinete, tela, teclado e suporte. Os demais modelos mantêm suas referências a texturas vanilla e recursos do mod já presentes. Esta alteração não importa modelos ou texturas externos; portanto, nenhum novo crédito externo é necessário. Consulte `ASSET_SOURCES.md` e `MODEL_CREDITS.md` para pesquisas de assets anteriores que ainda não foram integradas.

## Compilar e testar

Requisitos: Java 21 e Gradle 8.12.1.

```sh
gradle build --no-daemon
```

O build executa os testes JUnit e as verificações de recursos. O JAR é gerado em `build/libs/`.

Para conferir manualmente o conteúdo do JAR:

```sh
jar tf build/libs/blocktech-0.1.0.jar
```

Procure por `assets/blocktech/blockstates/`, `assets/blocktech/models/`, `assets/blocktech/textures/` e `fabric.mod.json`.
