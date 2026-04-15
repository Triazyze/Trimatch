<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import BaseModal from '@/components/BaseModal.vue'
import { ref, onMounted } from 'vue'
import type { GemSkinSet, GemSkin } from '../types/types'
import { getAPIData, sendAPIData } from '../services/api'
import { useModal } from '@/services/useModal'

const gemSkins = ref<GemSkin[]>([])
const gemSkinSets = ref<GemSkinSet[]>([])

const modal = useModal()

onMounted(async () => {
  gemSkins.value = await getAPIData<GemSkin[]>('/gemskins')
  gemSkinSets.value = await getAPIData<GemSkinSet[]>('/gemskinsets')
})

function createGemSkin() {
  modal.openModal({
    title: 'Nom de la gemme ?',
    showInput: true,
    confirmText: 'Créer',
    onConfirm: async (name: string) => {
      if (!name) return
      const created = await sendAPIData<GemSkin>('/gemskins', 'POST', { name })
      gemSkins.value.push(created)
    },
  })
}

function createGemSkinSet() {
  modal.openModal({
    title: 'Nom du set de gemmes ?',
    showInput: true,
    confirmText: 'Créer',
    onConfirm: async (name: string) => {
      if (!name) return
      const created = await sendAPIData<GemSkinSet>('/gemskinsets', 'POST', { name })
      gemSkinSets.value.push(created)
    },
  })
}
</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page">
      <header class="flex flex-wrap items-center justify-between gap-4">
        <h1 class="panel-title-lg">Edition</h1>
        <div class="flex flex-wrap gap-2">
          <button class="btn-ghost" @click="createGemSkin()">Créer une gemme</button>
          <button class="btn-ghost" @click="createGemSkinSet()">Créer un set</button>
        </div>
      </header>

      <section class="mt-6 grid gap-6 lg:grid-cols-2">
        <div class="grid gap-6">
          <section class="panel">
            <div class="flex items-center justify-between gap-3">
              <h2 class="panel-title-lg">Gemmes Communes</h2>
              <p class="panel-muted">Disponibles pour tous</p>
            </div>
            <div class="mt-4 grid gap-3 sm:grid-cols-2 xl:grid-cols-3">
              <RouterLink
                v-for="gemSkin in gemSkins"
                :key="gemSkin.gemSkinId"
                class="tile tile-interactive"
                :to="{ name: 'gemme-edition', params: { id: gemSkin.gemSkinId } }"
              >
                {{ gemSkin.name }}
              </RouterLink>
            </div>
          </section>

          <section class="panel">
            <div class="flex items-center justify-between gap-3">
              <h2 class="panel-title-lg">Sets communs</h2>
              <p class="panel-muted">Disponibles pour tous</p>
            </div>
            <div class="mt-4 grid gap-3 sm:grid-cols-2 xl:grid-cols-3">
              <RouterLink
                v-for="gemSkinSet in gemSkinSets"
                :key="gemSkinSet.gemSkinSetId"
                class="tile tile-interactive"
                :to="{ name: 'gemmeset-edition', params: { id: gemSkinSet.gemSkinSetId } }"
              >
                {{ gemSkinSet.name }}
              </RouterLink>
            </div>
          </section>
        </div>

        <div class="grid gap-6">
          <section class="panel">
            <div class="flex items-center justify-between gap-3">
              <h2 class="panel-title-lg">Mes Gemmes</h2>
              <p class="panel-muted">Espace utilisateur (bientôt)</p>
            </div>
            <p class="panel-text mt-4">
              Cette section s'activera quand on aura une separation "commun" / "utilisateur" dans l'API.
            </p>
          </section>

          <section class="panel">
            <div class="flex items-center justify-between gap-3">
              <h2 class="panel-title-lg">Mes Sets</h2>
              <p class="panel-muted">Espace utilisateur (bientôt)</p>
            </div>
            <p class="panel-text mt-4">
              Cette section s'activera quand on aura une separation "commun" / "utilisateur" dans l'API.
            </p>
          </section>
        </div>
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
