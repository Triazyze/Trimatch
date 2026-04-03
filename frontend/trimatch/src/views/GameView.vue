<script lang="ts" setup>
import { useRoute } from 'vue-router'
import Navbar from '@/components/NavBar.vue'
import ShapesComponent from '@/components/ShapesComponent.vue'
import FlyweightCounter from '@/components/FlyweightCounter.vue'

import { getAPIData } from '@/services/api'
import type { GemSkin } from '@/types/types'
import { GameGrid } from '@/services/game'
import type { Gem, GameGridDTO } from '@/types/gameTypes'
import { ref, onMounted, computed } from 'vue'

const rows = 8
const columns = 8
const gameGrid = ref<GameGrid | null>(null)
const gemSkins = ref<GemSkin[]>([])
const route = useRoute()
const gemSetId = Number(route.params.id)

onMounted(async () => {
  const dto = await getAPIData<GameGridDTO>(
    `/game/grid/${gemSetId}?rows=${rows}&columns=${columns}`,
  )
  const grid = new GameGrid(dto.rows, dto.columns, dto.seed)
  for (const gem of dto.gems) {
    grid.placeExistingGem(gem.score ?? 100, gem.row, gem.column, gem.gemSkinId)
  }
  gameGrid.value = grid
  gemSkins.value = await getAPIData<GemSkin[]>(`/gemskinsets/${gemSetId}/gemskins`)
})

const gemSkinMap = computed(() => {
  return new Map(gemSkins.value.map((skin) => [skin.gemSkinId, skin]))
})

const cells = computed(() => {
  const total = rows * columns
  const empty: Array<Gem | null> = Array.from({ length: total }, () => null)
  if (!gameGrid.value) return empty
  const gridGems = gameGrid.value.getGems()
  for (let row = 0; row < gridGems.length; row++) {
    const rowArr = gridGems[row]
    if (!rowArr) continue
    for (let col = 0; col < rowArr.length; col++) {
      const gem = rowArr[col]
      if (gem) {
        const index = row * columns + col
        if (index >= 0 && index < total) {
          empty[index] = gem
        }
      }
    }
  }
  return empty
})

const flatGems = computed(() => {
  if (!gameGrid.value) return [] as Gem[]
  const list: Gem[] = []
  for (const row of gameGrid.value.getGems()) {
    for (const gem of row) {
      if (gem) list.push(gem)
    }
  }
  return list
})

const selectedGem1 = ref<{ row: number; col: number } | null>(null)
const selectedGem2 = ref<{ row: number; col: number } | null>(null)

function isSelected(row: number, col: number) {
  return (
    (selectedGem1.value?.row === row && selectedGem1.value?.col === col) ||
    (selectedGem2.value?.row === row && selectedGem2.value?.col === col)
  )
}

function onCellClick(row: number, col: number) {
  if (!gameGrid.value) return

  if (!selectedGem1.value) {
    selectedGem1.value = { row, col }
    return
  }

  if (!selectedGem2.value) {
    selectedGem2.value = { row, col }

    const { row: r1, col: c1 } = selectedGem1.value
    const { row: r2, col: c2 } = selectedGem2.value

    try {
      const ok = gameGrid.value.swapGemCheckIsValid(r1, c1, r2, c2)
      if (ok) {
        const skinIds = gemSkins.value.map((s) => s.gemSkinId)
        gameGrid.value.resolveCascade(skinIds)
      }
    } catch { throw new Error("Coup illégal")
    } finally {
      selectedGem1.value = null
      selectedGem2.value = null
    }
  }
}
</script>

<template>
  <div class="min-h-screen">
    <Navbar />
    <main class="page">
      <div class="mx-auto w-full max-w-[560px]">
        <FlyweightCounter class="mb-4" :gems="flatGems" :skins="gemSkins" />
        <h2 class="panel-title-lg mb-4">Grille de jeu</h2>
        <div
          class="grid gap-2"
          :style="{ gridTemplateColumns: `repeat(${columns}, minmax(0, 1fr))` }"
        >
          <div
            v-for="(cell, index) in cells"
            :key="index"
            @click="onCellClick(Math.floor(index / columns), index % columns)"
            class="aspect-square rounded-lg border border-white/10 bg-white/5 p-2 transition"
            :class="isSelected(Math.floor(index / columns), index % columns) ? 'ring-2 ring-white/80' : ''"
          >
            <svg
              v-if="cell && gemSkinMap.get(cell.skinId)"
              class="h-full w-full"
              viewBox="0 0 100 100"
            >
              <ShapesComponent
                v-for="(shape, shapeIndex) in gemSkinMap.get(cell.skinId)?.shapes"
                :key="shape.shapeId ?? shapeIndex"
                :shape="shape"
              />
            </svg>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>
