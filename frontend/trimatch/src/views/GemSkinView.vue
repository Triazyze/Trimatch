<script lang="ts" setup>
import Navbar from '@/components/NavBar.vue'
import ShapesComponent from '@/components/ShapesComponent.vue'
import BaseModal from '@/components/BaseModal.vue'
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import type { GemSkin, Shape } from '../types/types'
import { deleteAPIData, getAPIData, sendAPIData } from '../services/api'
import { useModal } from '@/services/useModal'

const gemSkinServer = ref<GemSkin | null>(null)
const gemSkinDraft = ref<GemSkin | null>(null)
const route = useRoute()
const router = useRouter()
const gemId = Number(route.params.id)

const modal = useModal()

onMounted(async () => {
  gemSkinServer.value = await getAPIData<GemSkin>(`/gemskins/${gemId}`)
  gemSkinDraft.value = JSON.parse(JSON.stringify(gemSkinServer.value))
})

const selectedId = ref<number | null>(null)
const selectedShape = ref<Shape | null>(null)

function selectShape(shape: Shape) {
  selectedId.value = shape.shapeId
  selectedShape.value = shape
}

function addShape(type: 'circle' | 'rectangle' | 'triangle') {
  const newShape: Shape = {
    shapeId: null,
    localId: Date.now(),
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
  if (!gemSkinDraft.value || !selectedShape.value) return
  gemSkinDraft.value.shapes = gemSkinDraft.value.shapes.filter((s) => s !== selectedShape.value)
  selectedShape.value = null
  selectedId.value = null
}

function clearCanvas() {
  if (!gemSkinDraft.value) return
  gemSkinDraft.value.shapes = []
}

function resetDraft() {
  if (!gemSkinServer.value) return
  gemSkinDraft.value = JSON.parse(JSON.stringify(gemSkinServer.value))
  selectedShape.value = null
  selectedId.value = null
}

async function saveGem() {
  if (!gemSkinDraft.value) return
  const payload = JSON.parse(JSON.stringify(gemSkinDraft.value)) as GemSkin
  const shapes = payload.shapes.map((shape) => {
    // eslint-disable-next-line @typescript-eslint/no-unused-vars
    const { localId, ...rest } = shape
    return rest
  })

  const updated = await sendAPIData<GemSkin>(`/gemskins/${gemId}/shapes`, 'PUT', shapes)

  gemSkinServer.value = updated
  gemSkinDraft.value = JSON.parse(JSON.stringify(updated))
}

async function editGemSkinName(name: string) {
  if (!name) return

  await sendAPIData<GemSkin>(`/gemskins/${gemId}`, 'PUT', { name })

  gemSkinServer.value = await getAPIData(`/gemskins/${gemId}`)
  gemSkinDraft.value = JSON.parse(JSON.stringify(gemSkinServer.value))
  
}

async function deleteGemSkin() {
  await deleteAPIData(`/gemskins/${gemId}`)
  router.push('/edit')
}

function openEditModal() {
  modal.openModal({
    title: 'Nom de la gemme ?',
    showInput: true,
    confirmText: 'Mettre à jour',
    value: gemSkinDraft.value?.name ?? '',
    onConfirm: async (value) => {
      await editGemSkinName(value)
    },
  })
}

function openDeleteModal() {
  modal.openModal({
    title: 'Supprimer la gemme',
    message: 'Etes vous sur de vouloir supprimer la gemme ?',
    confirmText: 'Supprimer',
    onConfirm: async () => {
      await deleteGemSkin()
    },
  })
}

function openClearModal() {
  modal.openModal({
    title: 'Vider le canva',
    message: 'Voulez vous effacer toutes les formes ?',
    confirmText: 'Vider',
    onConfirm: () => {
      clearCanvas()
    },
  })
}

function openResetModal() {
  modal.openModal({
    title: 'Réinitialiser',
    message: "Voulez vous réinitialiser la gemme à l'état initial ?",
    confirmText: 'Réinitialiser',
    onConfirm: () => {
      resetDraft()
    },
  })
}

function openSaveModal() {
  modal.openModal({
    title: 'Sauvegarder',
    message: 'Voulez vous sauvegarder ?',
    confirmText: 'Sauvegarder',
    onConfirm: async () => {
      await saveGem()
    },
  })
}
</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page grid gap-6">
      <section class="grid gap-6 lg:grid-cols-2">
        <div class="panel">
          <div class="flex flex-wrap items-start justify-between gap-4">
            <div>
              <h2 class="panel-title-lg">
                Gemme actuelle:
                <span class="mt-1 text-2xl font-semibold text-white">{{ gemSkinDraft?.name }}</span>
              </h2>
            </div>
          </div>
          <div class="mt-4 flex flex-wrap gap-2">
            <button class="btn-ghost" @click="openEditModal()">Editer</button>
            <button class="btn-ghost" @click="openDeleteModal()">Supprimer</button>
          </div>
        </div>

        <div class="panel">
          <h2 class="panel-title">Options du canva</h2>
          <div class="mt-4 flex flex-wrap gap-2">
            <button @click="openClearModal()" class="btn-ghost">Vider le canva</button>
            <button @click="openResetModal()" class="btn-ghost">Revenir à la forme initiale</button>
            <button @click="openSaveModal()" class="btn-ghost">Sauvegarder</button>
          </div>
        </div>
      </section>

      <section class="grid gap-6 lg:grid-cols-[minmax(0,1fr)_360px]">
        <div class="panel">
          <h2 class="panel-title-lg">Zone d'edition</h2>
          <div class="mt-3 flex flex-wrap items-center justify-between gap-2 text-xs text-white/50">
            <span>Zone sauvegardee: 100 × 100</span>
            <div class="flex items-center gap-2 text-xs text-white/50">
              <span class="inline-block h-2 w-2 rounded-full" style="background: #ffffff"></span>
              <span>Cadre de sauvegarde</span>
            </div>
          </div>
          <div class="mt-6 grid place-items-center">
            <div class="w-full max-w-[440px] aspect-square rounded-2xl bg-[#0a0a10] p-4">
              <svg
                class="block h-full w-full rounded-xl bg-[radial-gradient(circle_at_30%_20%,rgba(255,255,255,0.06),transparent_55%),#0b0b12]"
                viewBox="-20 -20 140 140"
              >
                <rect x="-20" y="-20" width="140" height="140" fill="rgba(0,0,0,0.25)" />
                <rect
                  x="0"
                  y="0"
                  width="100"
                  height="100"
                  fill="none"
                  stroke="rgba(255,255,255,0.75)"
                  stroke-width="1.5"
                />
                <ShapesComponent
                  v-for="shape in gemSkinDraft?.shapes"
                  :key="shape.shapeId ?? shape.localId"
                  :shape="shape"
                  @shape-click="selectShape"
                />
              </svg>
            </div>
            <div class="mt-4 flex gap-4 text-sm text-white/60">
              <span>Aire: {{ Math.floor(gemSkinDraft?.totalArea ?? 0) }} px</span>
              <span>Périmètre: {{ Math.floor(gemSkinDraft?.totalPerimeter ?? 0) }} px</span>
            </div>
          </div>
        </div>

        <aside class="grid gap-6">
          <div class="panel">
            <h2 class="panel-title">Formes disponibles</h2>
            <ul class="mt-4 grid grid-cols-2 gap-3 text-sm text-white/70">
              <li class="rounded-lg border border-white/10 px-3 py-2">
                <button @click="addShape('circle')" class="mx-auto block">
                  <svg viewBox="0 0 50 50" width="32" height="32">
                    <circle cx="25" cy="25" r="12" fill="white" />
                  </svg>
                </button>
              </li>

              <li class="rounded-lg border border-white/10 px-3 py-2">
                <button @click="addShape('triangle')" class="mx-auto block">
                  <svg viewBox="0 0 50 50" width="32" height="32">
                    <polygon points="25 10, 40 40, 10 40" fill="white" />
                  </svg>
                </button>
              </li>

              <li class="rounded-lg border border-white/10 px-3 py-2">
                <button @click="addShape('rectangle')" class="mx-auto block">
                  <svg viewBox="0 0 50 50" width="32" height="32">
                    <rect x="13" y="13" width="24" height="24" fill="white" />
                  </svg>
                </button>
              </li>
            </ul>
          </div>

          <div class="panel">
            <h2 class="panel-title">Propriétés de la forme</h2>
            <div class="mt-4 flex flex-wrap gap-2">
              <button @click="removeShape()" class="btn-ghost">Supprimer la forme</button>
            </div>
            <div class="mt-4 grid gap-4">
              <div class="grid gap-2 rounded-xl border border-white/10 bg-white/5 px-3 py-3">
                <span class="text-xs uppercase tracking-wide text-white/50">Couleur</span>
                <div class="text-sm text-white/80">
                  <input
                    v-if="selectedShape"
                    type="color"
                    class="h-9 w-14 cursor-pointer rounded-lg border border-white/20 bg-transparent"
                    v-model="selectedShape.color"
                  />
                </div>
              </div>
              <div class="grid gap-2 rounded-xl border border-white/10 bg-white/5 px-3 py-3">
                <span class="text-xs uppercase tracking-wide text-white/50">Taille</span>
                <div class="grid gap-3 text-sm text-white/80">
                  <input
                    v-if="selectedShape?.name === 'circle'"
                    type="range"
                    min="1"
                    max="100"
                    class="h-2 w-full cursor-pointer appearance-none rounded-full bg-white/10"
                    v-model.number="selectedShape.radius"
                  />
                  <div v-else-if="selectedShape?.name === 'rectangle'" class="grid gap-3">
                    <span class="text-xs uppercase tracking-wide text-white/50">Longueur</span>
                    <input
                      type="range"
                      min="1"
                      max="100"
                      class="h-2 w-full cursor-pointer appearance-none rounded-full bg-white/10"
                      v-model.number="selectedShape.length"
                    />
                    <span class="text-xs uppercase tracking-wide text-white/50">Largeur</span>
                    <input
                      type="range"
                      min="1"
                      max="100"
                      class="h-2 w-full cursor-pointer appearance-none rounded-full bg-white/10"
                      v-model.number="selectedShape.width"
                    />
                  </div>
                  <input
                    v-else-if="selectedShape?.name === 'triangle'"
                    type="range"
                    min="1"
                    max="100"
                    class="h-2 w-full cursor-pointer appearance-none rounded-full bg-white/10"
                    v-model.number="selectedShape.side"
                  />
                </div>
              </div>
              <div class="grid gap-2 rounded-xl border border-white/10 bg-white/5 px-3 py-3">
                <span class="text-xs uppercase tracking-wide text-white/50">Position</span>
                <div class="grid gap-3 text-sm text-white/80 md:grid-cols-2">
                  <div class="grid gap-2">
                    <span class="text-xs uppercase tracking-wide text-white/50">X</span>
                    <input
                      type="range"
                      min="0"
                      max="100"
                      v-if="selectedShape"
                      class="h-2 w-full cursor-pointer appearance-none rounded-full bg-white/10"
                      v-model.number="selectedShape.x"
                    />
                  </div>
                  <div class="grid gap-2">
                    <span class="text-xs uppercase tracking-wide text-white/50">Y</span>
                    <input
                      type="range"
                      min="0"
                      max="100"
                      v-if="selectedShape"
                      class="h-2 w-full cursor-pointer appearance-none rounded-full bg-white/10"
                      v-model.number="selectedShape.y"
                    />
                  </div>
                </div>
              </div>
            </div>
          </div>
        </aside>
      </section>
    </main>

    <BaseModal
      v-model:open="modal.open"
      v-model="modal.value"
      :title="modal.title"
      :message="modal.message"
      :showInput="modal.showInput"
      :confirmText="modal.confirmText"
      :cancelText="modal.cancelText"
      @confirm="modal.confirm"
      @cancel="modal.cancel"
    />
  </div>
</template>
