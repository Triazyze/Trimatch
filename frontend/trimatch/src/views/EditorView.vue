<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import { ref, onMounted } from 'vue'
import type { GemSkinSet, GemSkin } from '../types/types'
import { getAPIData, sendAPIData } from '../services/api'

const gemSkins = ref<GemSkin[]>([])
const gemSkinSets = ref<GemSkinSet[]>([])

onMounted(async () => {
  gemSkins.value = await getAPIData<GemSkin[]>('/gemskins')
  gemSkinSets.value = await getAPIData<GemSkinSet[]>('/gemskinsets')
})

async function createGemSkin() {
  const name = prompt('Nom de la gemme ?')
  if (!name) return

  const created = await sendAPIData<GemSkin>('/gemskins', 'POST', { name })

  gemSkins.value.push(created)
}

async function createGemSkinSet() {
  const name = prompt('Nom du set ?')
  if (!name) return

  const created = await sendAPIData<GemSkinSet>('/gemskinsets', 'POST', { name })

  gemSkinSets.value.push(created)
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
  </div>
</template>
