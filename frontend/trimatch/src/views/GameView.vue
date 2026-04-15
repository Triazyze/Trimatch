<script lang="ts" setup>
import { useRoute } from 'vue-router'
import Navbar from '@/components/NavBar.vue'
import ShapesComponent from '@/components/ShapesComponent.vue'
// eslint-disable-next-line @typescript-eslint/no-unused-vars
import FlyweightCounter from '@/components/FlyweightCounter.vue'
import { useMatch3Game } from '@/services/gameAnimations'

const rows = 8
const columns = 8
const route = useRoute()
const gemSetId = Number(route.params.id)
// eslint-disable-next-line @typescript-eslint/no-unused-vars
const { gemSkins, gemSkinMap, cells, flatGems, gridRef, isResolving, onCellClick, isSelected, isMatched, gemStyle } =
  useMatch3Game({ rows, columns, gemSetId })
</script>

<template>
  <div class="min-h-screen">
    <Navbar />
    <main class="page">
      <div class="mx-auto w-full max-w-[560px]">
        <!-- <FlyweightCounter class="mb-4" :gems="flatGems" :skins="gemSkins" /> -->
        <div
          ref="gridRef"
          class="grid gap-2"
          :style="{ gridTemplateColumns: `repeat(${columns}, minmax(0, 1fr))` }"
          :class="isResolving ? 'pointer-events-none' : ''"
        >
          <div
            v-for="(cell, index) in cells"
            :key="index"
            @click="onCellClick(Math.floor(index / columns), index % columns)"
            class="game-cell"
            :class="[
              isSelected(Math.floor(index / columns), index % columns) ? 'ring-2 ring-white/80' : '',
              isMatched(Math.floor(index / columns), index % columns)
                ? 'ring-2 ring-amber-300/80 bg-amber-300/10'
                : '',
            ]"
          >
            <div
              v-if="cell && gemSkinMap.get(cell.skinId)"
              class="gem-sprite h-full w-full"
              :style="gemStyle(cell)"
            >
              <svg class="cell-svg h-full w-full" viewBox="0 0 100 100">
                <ShapesComponent
                  v-for="(shape, shapeIndex) in gemSkinMap.get(cell.skinId)?.shapes"
                  :key="shape.shapeId ?? shapeIndex"
                  :shape="shape"
                />
              </svg>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>
