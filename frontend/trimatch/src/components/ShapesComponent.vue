<script lang="ts" setup>
import type { Shape } from '@/types/types'

defineProps<{ shape: Shape }>()

const emit = defineEmits<{
  (e: 'shape-click', shape: Shape): void
}>()

function trianglePoints(shape: Shape) {
  const side = shape.side ?? 0
  const height = (side * Math.sqrt(3)) / 2
  const x = shape.x
  const y = shape.y
  return `${x},${y + height} ${x + side}, ${y + height} ${x + side / 2}, ${y}`
}
</script>

<template>
  <circle
    v-if="shape.name === 'circle'"
    :cx="shape.x + (shape.radius ?? 0)"
    :cy="shape.y + (shape.radius ?? 0)"
    :r="shape.radius ?? 0"
    :fill="shape.color"
    :class="{ 'cursor-pointer': $attrs.onShapeClick }"
    @click="emit('shape-click', shape)"
  />
  <rect
    v-else-if="shape.name === 'rectangle'"
    :x="shape.x"
    :y="shape.y"
    :width="shape.length ?? 0"
    :height="shape.width ?? 0"
    :fill="shape.color"
    :class="{ 'cursor-pointer': $attrs.onShapeClick }"
    @click="emit('shape-click', shape)"
  />
  <polygon
    v-else-if="shape.name === 'triangle'"
    :points="trianglePoints(shape)"
    :fill="shape.color"
    :class="{ 'cursor-pointer': $attrs.onShapeClick }"
    @click="emit('shape-click', shape)"
  />
</template>
