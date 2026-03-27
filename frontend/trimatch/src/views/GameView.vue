<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
import { ref, onMounted } from 'vue';
import type { GemSkin } from '../types/types';
import { getAPIData } from '../services/api';

const gemSkins = ref<GemSkin[]>([])

onMounted(async () => {
  gemSkins.value = await getAPIData<GemSkin[]>('/gemskins')
})

</script>

<template>
  <div class="min-h-screen">
    <Navbar />
  </div>
</template>
