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

    <main class="page page-grid">
      <section class="panel">
        <h2 class="panel-title-lg">Zone d'edition </h2>
        <div class="panel-divider mt-6 grid h-80 place-items-center">
          <p class="panel-muted">Canvas / SVG a venir</p>
        </div>
      </section>

      <section class="grid gap-6">
        <div class="panel">
          <h2 class="panel-title">Gemme actuelle: {{ gemSkins[0]?.name }}</h2>
          <div class="mt-4 flex flex-wrap gap-2">
            <button class="btn-ghost">
              Vider le canva
            </button>
            <button class="btn-ghost">
              Retour en arrière
            </button>
            <button class="btn-ghost">
              Sauvegarder
            </button>
          </div>
        </div>

        <div class="panel">
          <h2 class="panel-title">Formes disponibles</h2>
          <ul class="panel-text mt-4 grid grid-cols-2 gap-3">
            <li class="list-item">Rond</li>
            <li class="list-item">Triangle</li>
            <li class="list-item">Carre</li>
          </ul>
        </div>

        <div class="panel">
          <h2 class="panel-title">Proprietes</h2>
          <div class="panel-text mt-4 grid gap-3">
            <div class="row-item">
              <span>Couleur</span>
              <span class="text-white/50">#00B3FF</span>
            </div>
            <div class="row-item">
              <span>Taille</span>
              <span class="text-white/50">64 px</span>
            </div>
            <div class="row-item">
              <span>Position X</span>
              <span class="text-white/50">0</span>
              <span>Position Y</span>
              <span class="text-white/50">0</span>
            </div>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>
