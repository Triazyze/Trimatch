<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import { ref, onMounted } from 'vue'
import type { GemSet, GemSkin } from '../types/types'
import { getAPIData, sendAPIData } from '../services/api'

const gemSkins = ref<GemSkin[]>([])
const gemSets = ref<GemSet[]>([])

onMounted(async () => {
  gemSkins.value = await getAPIData<GemSkin[]>('/gemskins')
  gemSets.value = await getAPIData<GemSet[]>('/gemskinsets')
})

async function createGemSkin() {
  const name = prompt('Nom de la gemme ?')
  if (!name) return

  const created = await sendAPIData<GemSkin>('/gemskins', 'POST', { name })

  gemSkins.value.push(created)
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
          <button class="btn-ghost" @click="createGemSkin()">Créer nouvelle gemme</button>
        </div>
      </div>
      <div class="card-list">
        <RouterLink
          v-for="gemSet in gemSets"
          :key="gemSet.gemSkinSetId"
          class="card-link"
          :to="{ name: 'gemme-edition', params: { id: gemSet.gemSkinSetId } }"
        >
          {{ gemSet.name }}
        </RouterLink>
      </div>
    </main>
  </div>
</template>
