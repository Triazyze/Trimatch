<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
import { ref, onMounted } from 'vue';
import type { GemSkin } from '../types/types';
import { fetchAPIData } from '../services/api';

const gemSkin = ref<GemSkin[]>([])

onMounted(async () => {
  gemSkin.value = await fetchAPIData<GemSkin[]>('/gemskins')
})

</script>

<template>
  <div class="app-shell">
    <Navbar />

    <main class="page page-grid">
        <RouterLink class="btn-ghost" to="/edit">Edition</RouterLink>
        <RouterLink class="btn-ghost" to="/game">Jouer</RouterLink>
    </main>
  </div>
</template>
