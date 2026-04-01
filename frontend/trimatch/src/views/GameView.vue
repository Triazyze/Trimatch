<script lang="ts" setup>
import { useRoute } from 'vue-router'
import Navbar from '@/components/NavBar.vue'
import ShapesComponent from '@/components/ShapesComponent.vue'
import FlyweightCounter from '@/components/FlyweightCounter.vue'

import { getAPIData } from '@/services/api'
import type { GameGrid, Gem, GemSkin } from '@/types/types'
import { ref, onMounted, computed } from 'vue'

const rows = 8
const columns = 8
const gameGrid = ref<GameGrid | null>(null)
const gemSkins = ref<GemSkin[]>([])
const route = useRoute()
const gemSetId = Number(route.params.id)

onMounted(async () => {
  gameGrid.value = await getAPIData<GameGrid>(
    `/game/grid/${gemSetId}?rows=${rows}&columns=${columns}`,
  )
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
</script>

<template>
  <div class="min-h-screen">
    <Navbar />
    <main class="page">
      <div class="mx-auto w-full max-w-[560px]">
        <h2 class="panel-title-lg mb-4">Grille de jeu</h2>
        <FlyweightCounter
          class="mb-4"
          :gems="gameGrid?.gems ?? []"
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
              v-if="cell && gemSkinMap.get(cell.gemSkinId)"
              class="h-full w-full"
              viewBox="0 0 100 100"
            >
              <ShapesComponent
                v-for="(shape, shapeIndex) in gemSkinMap.get(cell.gemSkinId)?.shapes"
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
