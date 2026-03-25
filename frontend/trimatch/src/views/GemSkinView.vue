<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router'
import type { GemSkin, Shape } from '../types/types';
import { fetchAPIData } from '../services/api';

const gemSkin = ref<GemSkin | null>(null)
const serverShapes = ref<Shape[] | null>(null)
const draftShapes = ref<Shape[] | null>(null)
const route = useRoute()
const id = Number(route.params.id)

onMounted(async () => {
  gemSkin.value = await fetchAPIData<GemSkin>(`/gemskins/${id}`)
  serverShapes.value = await fetchAPIData<Shape[]>(`/gemskins/${id}/shapes`)
})

function trianglePoints(shape: Shape) {
  const side = shape.side ?? 0
  const height = (side * Math.sqrt(3)) / 2
  const x = shape.x
  const y = shape.y
  return `${x},${y + height} ${x + side}, ${y + height}, ${x + side/2}, ${y}`
}


</script>

<template>
  <div class="app-shell">
    <Navbar />

    <main class="page page-grid">
      <section class="panel">
        <h2 class="panel-title-lg">Zone d'edition </h2>
        <div class="panel-divider mt-6 grid h-80 place-items-center">
          <svg class="panel-muted" width="400" height="400" viewBox="0 0 100 100" style="background:#111">
            <g v-for="shape in serverShapes" :key="shape.shapeId">
              <circle v-if="shape.name === 'circle'" 
                :cx="shape.x + (shape.radius ?? 0)" :cy="shape.y + (shape.radius ?? 0)" 
                :r="shape.radius ?? 0" 
                :fill="shape.color" />
              <rect v-else-if="shape.name === 'rectangle'" 
                :x="shape.x" :y="shape.y" 
                :width="shape.length ?? 0" :height="shape.width ?? 0" 
                :fill="shape.color" />
              <polygon v-else-if="shape.name === 'triangle'" 
                :points=trianglePoints(shape) 
                :fill="shape.color" />
            </g>
          </svg>
        </div>
      </section>

      <section class="grid gap-6">
        <div class="panel">
          <h2 class="panel-title">Gemme actuelle: {{ gemSkin?.name }}</h2>
          <div class="mt-4 flex flex-wrap gap-2">
            <button class="btn-ghost">
              Vider le canva
            </button>
            <button class="btn-ghost">
              Retour en arrière
            </button>
            <button class="btn-ghost">
              Sauvegarder
            </button>
          </div>
        </div>

        <div class="panel">
          <h2 class="panel-title">Formes disponibles</h2>
          <ul class="panel-text mt-4 grid grid-cols-2 gap-3">
            <li class="list-item">Rond</li>
            <li class="list-item">Triangle</li>
            <li class="list-item">Carre</li>
          </ul>
        </div>

        <div class="panel">
          <h2 class="panel-title">Proprietes</h2>
          <div class="panel-text mt-4 grid gap-3">
            <div class="row-item">
              <span>Couleur</span>
              <span class="text-white/50">#00B3FF</span>
            </div>
            <div class="row-item">
              <span>Taille</span>
              <span class="text-white/50">64 px</span>
            </div>
            <div class="row-item">
              <span>Position X</span>
              <span class="text-white/50">0</span>
              <span>Position Y</span>
              <span class="text-white/50">0</span>
            </div>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>
