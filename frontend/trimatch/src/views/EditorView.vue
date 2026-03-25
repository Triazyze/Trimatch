<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
import { ref, onMounted } from 'vue';
import type { GemSkin } from '../types/types';
import { fetchAPIData } from '../services/api';

const gemSkins = ref<GemSkin[]>([])

onMounted(async () => {
  gemSkins.value = await fetchAPIData<GemSkin[]>('/gemskins')
  console.log(gemSkins.value)
})


</script>

<template>
  <div class="app-shell">
    <Navbar />

    <main class="page">
      <h2 class="panel-title-lg">Edition de gemmes</h2>
      <RouterLink class="btn-ghost" to='/edit/gem/'>Créer nouvelle gemme</RouterLink>
      <div class="page-grid">
        <RouterLink v-for="gemSkin in gemSkins" :key="gemSkin.gemSkinId" class="panel-title"
          :to="{ name: 'gemme-edition', params: { id: gemSkin.gemSkinId } }">
          {{ gemSkin.name }}
        </RouterLink>
      </div>
      <h2 class="panel-title-lg mt-10">Edition de set de gemmes</h2>
      <RouterLink class="btn-ghost" to='/edit/gemset'>Créer nouveau set</RouterLink>
    </main>
  </div>
</template>
