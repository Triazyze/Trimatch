<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
import { ref, onMounted } from 'vue';
import type { GemSkin } from '../types/types';
import { fetchAPIData } from '../services/api';

const gemSkins = ref<GemSkin[]>([])

onMounted(async () => {
  gemSkins.value = await fetchAPIData<GemSkin[]>('/gemskins')
})

</script>

<template>
  <div class="app-shell">
    <Navbar />
  </div>
</template>
