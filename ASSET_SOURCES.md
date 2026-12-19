# BlockTech device model sources

This release is intentionally limited to two devices: the existing Computer and Television blocks.

## Selected community models

### Computer
- Model: **Pc** by **@fluff_you**
- Source: https://blockbenchworkshop.com/pt-BR/model/fluff_you/pc
- Format: Minecraft Java block/item model (.bbmodel)
- Published license: Creative Commons Attribution 4.0 (CC BY 4.0)
- Required credit: “Pc” by @fluff_you, licensed under CC BY 4.0.
- Source page lists 12 elements and one 128×128 texture.

### Television
- Model: **TV** by **@slithersofficial**
- Source: https://blockbenchworkshop.com/pt-BR/model/slithersofficial/tv
- Format: Generic Blockbench model (.bbmodel)
- Published license: Creative Commons Attribution 4.0 (CC BY 4.0)
- Required credit: “TV” by @slithersofficial, licensed under CC BY 4.0.
- Source page lists 10 elements and six 32×32 textures.

## Integration status

The source assets have been identified and their attribution requirements recorded. The Blockbench Workshop download endpoint could not be retrieved in the current build environment, so these original .bbmodel files and their embedded texture files have **not** been copied into the mod yet. The current in-game Java block models remain the lightweight local models in `assets/blocktech/models/block/`; do not mistake those for the downloaded community assets.

Before shipping the original source files, convert/adapt their geometry and textures to Minecraft Java 1.21.1 block-model resources, preserve the creator credits, and test the result in Battly on Android.

## License links

- CC BY 4.0: https://creativecommons.org/licenses/by/4.0/
