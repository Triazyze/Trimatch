<script lang="ts" setup>
import { useRoute } from 'vue-router'
import Navbar from '../components/NavBar.vue'
import { getAPIData } from '@/services/api'
import type { GameGrid, Gem, GemSkin, Shape } from '@/types/types'
import { ref, onMounted, computed } from 'vue'

const rows = 8
const columns = 8
const gameGrid = ref<GameGrid | null>(null)
const gemSkins = ref<GemSkin[]>([])
const route = useRoute()
const gemSetId = Number(route.params.id)

onMounted(async () => {
  gameGrid.value = await getAPIData<GameGrid>(`/game/grid/${gemSetId}?rows=${rows}&columns=${columns}`)
  gemSkins.value = await getAPIData<GemSkin[]>(`/gemskinsets/${gemSetId}/gemskins`)
})

const gemSkinMap = computed(() => {
  return new Map(gemSkins.value.map((skin) => [skin.gemSkinId, skin]))
})

const cells = computed(() => {
  const total = rows * columns
  const empty: Array<Gem | null> = Array.from({ length: total }, () => null)
  if (!gameGrid.value) return empty
  for (const gem of gameGrid.value.gems) {
    const index = gem.row * columns + gem.column
    if (index >= 0 && index < total) {
      empty[index] = gem
    }
  }
  return empty
})

function trianglePoints(shape: Shape) {
  const side = shape.side ?? 0
  const height = (side * Math.sqrt(3)) / 2
  const x = shape.x
  const y = shape.y
  return `${x},${y + height} ${x + side}, ${y + height} ${x + side / 2}, ${y}`
}
</script>

<template>
  <div class="min-h-screen">
    <Navbar />
    <main class="page">
      <div class="mx-auto w-full max-w-[560px]">
        <h2 class="panel-title-lg mb-4">Grille de jeu</h2>
        <div class="grid gap-2" :style="{ gridTemplateColumns: `repeat(${columns}, minmax(0, 1fr))` }">
          <div
            v-for="(cell, index) in cells"
            :key="index"
            class="aspect-square rounded-lg border border-white/10 bg-white/5 p-2"
          >
            <svg
              v-if="cell && gemSkinMap.get(cell.gemSkinId)"
              class="h-full w-full"
              viewBox="0 0 100 100"
            >
              <g
                v-for="(shape, shapeIndex) in gemSkinMap.get(cell.gemSkinId)?.shapes"
                :key="shape.shapeId ?? shapeIndex"
              >
                <circle
                  v-if="shape.name === 'circle'"
                  :cx="shape.x + (shape.radius ?? 0)"
                  :cy="shape.y + (shape.radius ?? 0)"
                  :r="shape.radius ?? 0"
                  :fill="shape.color"
                />
                <rect
                  v-else-if="shape.name === 'rectangle'"
                  :x="shape.x"
                  :y="shape.y"
                  :width="shape.length ?? 0"
                  :height="shape.width ?? 0"
                  :fill="shape.color"
                />
                <polygon
                  v-else-if="shape.name === 'triangle'"
                  :points="trianglePoints(shape)"
                  :fill="shape.color"
                />
              </g>
            </svg>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>
