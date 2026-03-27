<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import type { GemSkin, GemSkinSet } from '../types/types'
import { getAPIData } from '../services/api'

// eslint-disable-next-line @typescript-eslint/no-unused-vars
const gemSkins = ref<GemSkin | null>(null)
const gemSkinSets = ref<GemSkinSet | null>(null)

const route = useRoute()
const id = Number(route.params.id)

onMounted(async () => {
  gemSkinSets.value = await getAPIData<GemSkinSet>(`/gemskinsets/${id}`)
})
</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page grid gap-6 lg:grid-cols-[1.2fr_0.8fr]">
      <section class="panel">
        <h2 class="panel-title-lg">Zone d'edition</h2>
      </section>

      <section class="grid gap-6">
        <div class="panel">
          <h2 class="panel-title">Set actuelle: {{ gemSkinSets?.name }}</h2>
          <div class="mt-4 flex flex-wrap gap-2">
            <button class="btn-ghost">Vider le canva</button>
            <button class="btn-ghost">Retour en arrière</button>
            <button class="btn-ghost">Sauvegarder</button>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>
