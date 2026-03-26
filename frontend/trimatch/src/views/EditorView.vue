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
  <div class="app-shell">
    <Navbar />

    <main class="page">
      <div class="section-header">
        <h2 class="panel-title-lg">Edition de gemmes</h2>
        <div class="section-actions">
          <button class="btn-ghost" @click="createGemSkin()">Créer nouvelle gemme</button>
        </div>
      </div>
      <div class="card-list">
        <RouterLink
          v-for="gemSkin in gemSkins"
          :key="gemSkin.gemSkinId"
          class="card-link"
          :to="{ name: 'gemme-edition', params: { id: gemSkin.gemSkinId } }"
        >
          {{ gemSkin.name }}
        </RouterLink>
      </div>
      <div class="section-header mt-10">
        <h2 class="panel-title-lg">Edition de set de gemmes</h2>
        <div class="section-actions">
          <button class="btn-ghost" @click="createGemSkinSet()">Créer nouveau set</button>
        </div>
      </div>
      <div class="card-list">
        <RouterLink
          v-for="gemSkinSet in gemSkinSets"
          :key="gemSkinSet.gemSkinSetId"
          class="card-link"
          :to="{ name: 'gemmeset-edition', params: { id: gemSkinSet.gemSkinSetId } }"
        >
          {{ gemSkinSet.name }}
        </RouterLink>
      </div>
    </main>
  </div>
</template>
