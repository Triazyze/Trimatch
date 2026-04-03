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
  <aside class="space-y-4">
    <section class="rounded-2xl border border-white/10 bg-white/5 p-4 backdrop-blur-sm">
      <h2 class="mb-3 text-sm uppercase tracking-[0.2em] text-white/50">Avec Flyweight</h2>

      <div class="space-y-2">
        <div class="flex items-baseline justify-between gap-4">
          <span class="text-sm text-white/60">Gemmes</span>
          <span class="text-xl font-semibold text-white">{{ gemCount }}</span>
        </div>
        <div class="flex items-baseline justify-between gap-4">
          <span class="text-sm text-white/60">Skins chargés</span>
          <span class="text-xl font-semibold text-emerald-300">{{ uniqueSkinCount }}</span>
        </div>
        <div class="flex items-baseline justify-between gap-4">
          <span class="text-sm text-white/60">Formes chargées</span>
          <span class="text-xl font-semibold text-sky-300">{{ uniqueShapeCount }}</span>
        </div>
      </div>
    </section>

    <section class="rounded-2xl border border-white/10 bg-white/5 p-4 backdrop-blur-sm">
      <h2 class="mb-3 text-sm uppercase tracking-[0.2em] text-white/50">Sans Flyweight</h2>

      <div class="space-y-2">
        <div class="flex items-baseline justify-between gap-4">
          <span class="text-sm text-white/60">Gemmes</span>
          <span class="text-xl font-semibold text-white">{{ gemCount }}</span>
        </div>
        <div class="flex items-baseline justify-between gap-4">
          <span class="text-sm text-white/60">Skins chargés</span>
          <span class="text-xl font-semibold text-rose-300">{{ gemCount }}</span>
        </div>
        <div class="flex items-baseline justify-between gap-4">
          <span class="text-sm text-white/60">Formes chargées</span>
          <span class="text-xl font-semibold text-amber-300">{{
            uniqueShapeCount * gemCount
          }}</span>
        </div>
      </div>
    </section>
  </aside>
</template>
