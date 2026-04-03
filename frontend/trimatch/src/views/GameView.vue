<script lang="ts" setup>
import { useRoute } from 'vue-router'
import Navbar from '@/components/NavBar.vue'
import ShapesComponent from '@/components/ShapesComponent.vue'
import FlyweightCounter from '@/components/FlyweightCounter.vue'

import { getAPIData } from '@/services/api'
import type { GemSkin } from '@/types/types'
import { GameGrid } from '@/services/game'
import type { Gem } from '@/types/gameTypes'
import { ref, onMounted, computed } from 'vue'

type GameGridDTO = {
  rows: number
  columns: number
  seed?: number
  gems: Array<{ row: number; column: number; gemSkinId: number; score?: number }>
}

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
    for (let col = 0; col < gridGems[row].length; col++) {
      const gem = gridGems[row][col]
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
</script>

<template>
  <div class="min-h-screen">
    <Navbar />
    <main class="page">
      <div class="mx-auto w-full max-w-[560px]">
        <h2 class="panel-title-lg mb-4">Grille de jeu</h2>
        <FlyweightCounter
          class="mb-4"
          :gems="flatGems"
          :skins="gemSkins"
        />
        <div
          class="grid gap-2"
          :style="{ gridTemplateColumns: `repeat(${columns}, minmax(0, 1fr))` }"
        >
          <div
            v-for="(cell, index) in cells"
            :key="index"
            class="aspect-square rounded-lg border border-white/10 bg-white/5 p-2"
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
