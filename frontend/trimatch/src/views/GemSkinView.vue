<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import type { GemSkin, Shape } from '../types/types'
import { getAPIData } from '../services/api'

const gemSkinServer = ref<GemSkin | null>(null)
const gemSkinDraft = ref<GemSkin | null>(null)
const route = useRoute()
const gemId = Number(route.params.id)

onMounted(async () => {
  gemSkinServer.value = await getAPIData<GemSkin>(`/gemskins/${gemId}`)
  gemSkinDraft.value = JSON.parse(JSON.stringify(gemSkinServer.value))
})

// Permet de calculier les points pour construire un triangle
function trianglePoints(shape: Shape) {
  const side = shape.side ?? 0
  const height = (side * Math.sqrt(3)) / 2
  const x = shape.x
  const y = shape.y
  return `${x},${y + height} ${x + side}, ${y + height} ${x + side / 2}, ${y}`
}

const selectedId = ref<number | null>(null)
const selectedShape = ref<Shape | null>(null)

function selectShape(shape: Shape) {
  selectedId.value = shape.shapeId
  selectedShape.value = shape
}

function addShape(type: 'circle' | 'rectangle' | 'triangle') {
  const newShape: Shape = {
    shapeId: Date.now(),
    gemSkinId: gemSkinDraft.value?.gemSkinId ?? 0,
    name: type,
    color: '#FFFFFF',
    x: 10,
    y: 10,
    radius: null,
    length: null,
    width: null,
    side: null,
  }

  if (type === 'circle') {
    newShape.radius = 15
  } else if (type === 'rectangle') {
    newShape.length = 20
    newShape.width = 20
  } else {
    newShape.side = 30
  }

  gemSkinDraft.value?.shapes.push(newShape)
}

function removeShape() {
  const id = selectedId.value
  if (id == null || !gemSkinDraft.value) return

  gemSkinDraft.value.shapes = gemSkinDraft.value.shapes.filter(s => s.shapeId !== id)
}

</script>

<template>
  <div class="app-shell">
    <Navbar />

    <main class="page page-grid">
      <section class="panel">
        <h2 class="panel-title-lg">Zone d'edition</h2>
        <div class="canvas-shell">
          <div class="canvas-frame">
            <svg class="canvas-stage" viewBox="0 0 100 100">
              <g v-for="shape in gemSkinDraft?.shapes" :key="shape.shapeId">
                <circle
                  v-if="shape.name === 'circle'"
                  :cx="shape.x + (shape.radius ?? 0)"
                  :cy="shape.y + (shape.radius ?? 0)"
                  :r="shape.radius ?? 0"
                  :fill="shape.color"
                  @click="selectShape(shape)"
                />
                <rect
                  v-else-if="shape.name === 'rectangle'"
                  :x="shape.x"
                  :y="shape.y"
                  :width="shape.length ?? 0"
                  :height="shape.width ?? 0"
                  :fill="shape.color"
                  @click="selectShape(shape)"
                />
                <polygon
                  v-else-if="shape.name === 'triangle'"
                  :points="trianglePoints(shape)"
                  :fill="shape.color"
                  @click="selectShape(shape)"
                />
              </g>
            </svg>
          </div>
        </div>
      </section>

      <section class="grid gap-6">
        <div class="panel">
          <h2 class="panel-title">Gemme actuelle: {{ gemSkinDraft?.name }}</h2>
          <div class="editor-actions">
            <button class="btn-ghost">Vider le canva</button>
            <button class="btn-ghost">Retour en arrière</button>
            <button class="btn-ghost">Sauvegarder</button>
          </div>
        </div>

        <div class="panel">
          <h2 class="panel-title">Formes disponibles</h2>
          <ul class="panel-text mt-4 grid grid-cols-2 gap-3">
            <li class="list-item">
              <button @click="addShape('circle')" style="display: block; margin: auto">
                <svg viewBox="0 0 50 50" width="32" height="32">
                  <circle cx="25" cy="25" r="12" fill="white" />
                </svg>
              </button>
            </li>

            <li class="list-item">
              <button @click="addShape('triangle')" style="display: block; margin: auto">
                <svg viewBox="0 0 50 50" width="32" height="32">
                  <polygon points="25 10, 40 40, 10 40" fill="white" />
                </svg>
              </button>
            </li>

            <li class="list-item">
              <button @click="addShape('rectangle')" style="display: block; margin: auto">
                <svg viewBox="0 0 50 50" width="32" height="32">
                  <rect x="13" y="13" width="24" height="24" fill="white" />
                </svg>
              </button>
            </li>
          </ul>
        </div>

        <div class="panel">
          <h2 class="panel-title">Propriétés de la forme</h2>
          <button @click=removeShape() class="btn-ghost">Supprimer la forme</button>
          <div class="panel-text mt-4 grid gap-3">
            <div class="row-item">
              <span>Couleur</span>
              <input
                v-if="selectedShape"
                type="color"
                class="text-white/50"
                v-model="selectedShape.color"
              />
            </div>
            <div class="row-item">
              <span>Taille</span>
              <input
                v-if="selectedShape?.name === 'circle'"
                type="range"
                min="1"
                max="100"
                class="text-white/50"
                v-model.number="selectedShape.radius"
              />
              <div v-else-if="selectedShape?.name === 'rectangle'">
                <input
                  type="range"
                  min="1"
                  max="100"
                  class="text-white/50"
                  v-model.number="selectedShape.length"
                />
                <input
                  type="range"
                  min="1"
                  max="100"
                  class="text-white/50"
                  v-model.number="selectedShape.width"
                />
              </div>
              <input
                v-else-if="selectedShape?.name === 'triangle'"
                type="range"
                min="1"
                max="100"
                class="text-white/50"
                v-model.number="selectedShape.side"
              />
            </div>
            <div class="row-item">
              <span>Position X</span>
              <input
                type="range"
                min="1"
                max="100"
                v-if="selectedShape"
                class="text-white/50"
                v-model.number="selectedShape.x"
              />
              <span>Position Y</span>
              <input
                type="range"
                min="1"
                max="100"
                v-if="selectedShape"
                class="text-white/50"
                v-model.number="selectedShape.y"
              />
            </div>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>
