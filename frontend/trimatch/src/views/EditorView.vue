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
      <div class="flex flex-wrap items-center justify-between gap-4">
        <h2 class="panel-title-lg">Edition de gemmes</h2>
        <div class="flex flex-wrap gap-2">
          <button class="btn-ghost" @click="createGemSkin()">Créer nouvelle gemme</button>
        </div>
      </div>
      <div class="mt-6 grid gap-3 sm:grid-cols-2 lg:grid-cols-3">
        <RouterLink
          v-for="gemSkin in gemSkins"
          :key="gemSkin.gemSkinId"
          class="rounded-xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-white/80 transition hover:border-white/30 hover:bg-white/10"
          :to="{ name: 'gemme-edition', params: { id: gemSkin.gemSkinId } }"
        >
          {{ gemSkin.name }}
        </RouterLink>
      </div>
      <div class="mt-10 flex flex-wrap items-center justify-between gap-4">
        <h2 class="panel-title-lg">Edition de set de gemmes</h2>
        <div class="flex flex-wrap gap-2">
          <button class="btn-ghost" @click="createGemSkinSet()">Créer nouveau set</button>
        </div>
      </div>
      <div class="mt-6 grid gap-3 sm:grid-cols-2 lg:grid-cols-3">
        <RouterLink
          v-for="gemSkinSet in gemSkinSets"
          :key="gemSkinSet.gemSkinSetId"
          class="rounded-xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-white/80 transition hover:border-white/30 hover:bg-white/10"
          :to="{ name: 'gemmeset-edition', params: { id: gemSkinSet.gemSkinSetId } }"
        >
          {{ gemSkinSet.name }}
        </RouterLink>
      </div>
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
