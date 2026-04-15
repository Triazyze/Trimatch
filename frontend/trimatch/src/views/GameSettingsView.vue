<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import BaseModal from '@/components/BaseModal.vue'
import ShapesComponent from '@/components/ShapesComponent.vue'
import { ref, onMounted } from 'vue'
import type { GemSkin, GemSkinSet } from '../types/types'
import { getAPIData } from '../services/api'
import { useModal } from '@/services/useModal'

const gemSkinSets = ref<GemSkinSet[]>([])
const myGemSkinSets = ref<GemSkinSet[]>([])
const setGemSkins = ref<Map<number, GemSkin[]>>(new Map())

const modal = useModal()

onMounted(async () => {
  gemSkinSets.value = await getAPIData<GemSkinSet[]>('/gemskinsets')
  await loadGemSkinsForSets(gemSkinSets.value)
})

async function loadGemSkinsForSets(sets: GemSkinSet[]) {
  const entries = await Promise.all(
    sets.map(async (set) => {
      const skins = await getAPIData<GemSkin[]>(`/gemskinsets/${set.gemSkinSetId}/gemskins`)
      return [set.gemSkinSetId, skins] as const
    }),
  )
  setGemSkins.value = new Map(entries)
}

function previewSkinsForSet(setId: number) {
  return setGemSkins.value.get(setId) ?? []
}

</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page">
      <header class="flex flex-col gap-2">
        <h1 class="panel-title-lg">Jouer</h1>
        <p class="panel-title text-sm panel-text">Selectionne un set pour lancer une partie</p>
      </header>

      <section class="mt-6 grid gap-6 lg:grid-cols-2">
        <section class="panel">
          <div class="flex items-center justify-between gap-3">
            <h2 class="panel-title-lg">Sets communs</h2>
          </div>
          <div class="mt-4 grid gap-3 sm:grid-cols-2">
            <RouterLink
              v-for="gemSkinSet in gemSkinSets"
              :key="gemSkinSet.gemSkinSetId"
              class="tile tile-lg tile-interactive"
              :to="{ name: 'jouer', params: { id: gemSkinSet.gemSkinSetId } }"
            >
              <div class="text-lg font-semibold text-white">{{ gemSkinSet.name }}</div>
              <div class="mt-4 flex flex-wrap gap-2">
                <div
                  v-for="gemSkin in previewSkinsForSet(gemSkinSet.gemSkinSetId)"
                  :key="gemSkin.gemSkinId"
                  class="gem-preview"
                  :title="gemSkin.name"
                >
                  <svg class="gem-preview-svg" viewBox="0 0 100 100" aria-hidden="true">
                    <ShapesComponent
                      v-for="(shape, shapeIndex) in gemSkin.shapes"
                      :key="shape.shapeId ?? shapeIndex"
                      :shape="shape"
                    />
                  </svg>
                </div>
              </div>
            </RouterLink>
          </div>
        </section>

        <section class="panel">
          <div class="flex items-center justify-between gap-3">
            <h2 class="panel-title-lg">Mes sets</h2>
          </div>
          <div v-if="myGemSkinSets.length > 0" class="mt-4 grid gap-3 sm:grid-cols-2">
            <RouterLink
              v-for="gemSkinSet in myGemSkinSets"
              :key="gemSkinSet.gemSkinSetId"
              class="tile tile-lg tile-interactive"
              :to="{ name: 'jouer', params: { id: gemSkinSet.gemSkinSetId } }"
            >
              <div class="text-lg font-semibold text-white">{{ gemSkinSet.name }}</div>
              <div class="mt-4 flex flex-wrap gap-2">
                <div
                  v-for="gemSkin in previewSkinsForSet(gemSkinSet.gemSkinSetId)"
                  :key="gemSkin.gemSkinId"
                  class="gem-preview"
                  :title="gemSkin.name"
                >
                  <svg class="gem-preview-svg" viewBox="0 0 100 100" aria-hidden="true">
                    <ShapesComponent
                      v-for="(shape, shapeIndex) in gemSkin.shapes"
                      :key="shape.shapeId ?? shapeIndex"
                      :shape="shape"
                    />
                  </svg>
                </div>
              </div>
            </RouterLink>
          </div>
          <p v-else class="panel-text mt-4">
            Cette section s'activera quand on aura une separation "commun" / "utilisateur" dans l'API.
          </p>
        </section>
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
