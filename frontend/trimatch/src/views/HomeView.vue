<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
import { ref, onMounted } from 'vue';
import type { GemSkin } from '../types/types';
import { getAPIData } from '../services/api';

const gemSkin = ref<GemSkin[]>([])

onMounted(async () => {
  gemSkin.value = await getAPIData<GemSkin[]>('/gemskins')
})

</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page grid gap-4 sm:grid-cols-2">
        <RouterLink class="btn-ghost" to="/edit">Edition</RouterLink>
        <RouterLink class="btn-ghost" to="/game">Jouer</RouterLink>
    </main>
  </div>
</template>
