<script lang="ts" setup>
import { computed } from 'vue'
import type { GemSkin } from '@/types/types'
import type { Gem } from '@/types/gameTypes'

const props = defineProps<{
  gems: Gem[]
  skins: GemSkin[]
}>()

const gemCount = computed(() => props.gems.length)
const uniqueSkinCount = computed(() => {
  const unique = new Set(props.gems.map((g) => g.skinId))
  return unique.size
})
const uniqueShapeCount = computed(() => {
  const unique = new Set<string>()
  for (const skin of props.skins) {
    for (const shape of skin.shapes) {
      const key =
        shape.shapeId !== null && shape.shapeId !== undefined
          ? `id:${shape.shapeId}`
          : `v:${shape.name}|${shape.color}|${shape.x}|${shape.y}|${shape.radius}|${shape.length}|${shape.width}|${shape.side}`
      unique.add(key)
    }
  }
  return unique.size
})
</script>

<template>
  <div class="rounded-lg border border-white/10 bg-white/5 px-3 py-2 text-2xl text-white/80">
    Gemmes: <strong class="text-white">{{ gemCount }}</strong>
    <div></div>
    Skins uniques: <strong class="text-white">{{ uniqueSkinCount }}</strong>
    Formes uniques: <strong class="text-white">{{ uniqueShapeCount }}</strong>
  </div>
</template>
