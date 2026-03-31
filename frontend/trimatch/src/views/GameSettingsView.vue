<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import BaseModal from '@/components/BaseModal.vue'
import { ref, onMounted } from 'vue'
import type { GemSkinSet } from '../types/types'
import { getAPIData } from '../services/api'
import { useModal } from '@/services/useModal'

const gemSkinSets = ref<GemSkinSet[]>([])

const modal = useModal()

onMounted(async () => {
  gemSkinSets.value = await getAPIData<GemSkinSet[]>('/gemskinsets')
})

</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page">
      <div class="mt-10 flex flex-wrap items-center justify-between gap-4">
        <h2 class="panel-title-lg">Choisir set de gemmes</h2>
      </div>
      <div class="mt-6 grid gap-3 sm:grid-cols-2 lg:grid-cols-3">
        <RouterLink
          v-for="gemSkinSet in gemSkinSets"
          :key="gemSkinSet.gemSkinSetId"
          class="rounded-xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-white/80 transition hover:border-white/30 hover:bg-white/10"
          :to="{ name: 'jouer', params: { id: gemSkinSet.gemSkinSetId } }"
        >
          {{ gemSkinSet.name }}
        </RouterLink>
      </div>
    </main>
    <BaseModal
      v-model:open="modal.open"
      v-model="modal.value"
      :title="modal.title"
      :message="modal.message"
      :showInput="modal.showInput"
      :confirmText="modal.confirmText"
      :cancelText="modal.cancelText"
      @confirm="modal.confirm"
      @cancel="modal.cancel"
    />
  </div>
</template>
