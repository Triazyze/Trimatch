<script lang="ts" setup>
import Navbar from '../components/NavBar.vue'
import BaseModal from '@/components/BaseModal.vue'
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import type { GemSkin, GemSkinSet } from '../types/types'
import { deleteAPIData, getAPIData, sendAPIData } from '../services/api'
import { useModal } from '@/services/useModal'

const gemSkins = ref<GemSkin[] | null>(null)
const allGemSkins = ref<GemSkin[]>([])
const gemSkinSet = ref<GemSkinSet | null>(null)

const route = useRoute()
const router = useRouter()
const gemSkinSetId = Number(route.params.id)

const modal = useModal()

onMounted(async () => {
  gemSkinSet.value = await getAPIData<GemSkinSet>(`/gemskinsets/${gemSkinSetId}`)
  gemSkins.value = await getAPIData<GemSkin[]>(`/gemskinsets/${gemSkinSetId}/gemskins`)
  allGemSkins.value = await getAPIData<GemSkin[]>('/gemskins')
})

const availableGemSkins = computed(() => {
  const inSet = new Set((gemSkins.value ?? []).map((skin) => skin.gemSkinId))
  return allGemSkins.value.filter((skin) => !inSet.has(skin.gemSkinId))
})

async function addGemSkinToSet(gemSkinId: number) {
  await sendAPIData(`/gemskinsets/${gemSkinSetId}/gemskins/${gemSkinId}`, 'POST', {})
  gemSkins.value = await getAPIData<GemSkin[]>(`/gemskinsets/${gemSkinSetId}/gemskins`)
}

async function removeGemSkinFromSet(gemSkinId: number) {
  await deleteAPIData(`/gemskinsets/${gemSkinSetId}/gemskins/${gemSkinId}`)
  gemSkins.value = await getAPIData<GemSkin[]>(`/gemskinsets/${gemSkinSetId}/gemskins`)
}

function editGemSkinSetName() {
  modal.openModal({
    title: 'Nom du set de gemmes ?',
    showInput: true,
    confirmText: 'Mettre à jour',
    onConfirm: async (name) => {
      if (!name) return
      const updated = await sendAPIData<GemSkinSet>(`/gemskinsets/${gemSkinSetId}`, 'PUT', { name })
      gemSkinSet.value = JSON.parse(JSON.stringify(updated))
    },
  })
}

function deleteGemSkinSet() {
  modal.openModal({
    title: 'Supprimer le set',
    message: 'Etes vous sur de vouloir supprimer ce set ?',
    confirmText: 'Supprimer',
    onConfirm: async () => {
      await deleteAPIData(`/gemskinsets/${gemSkinSetId}`)
      router.push('/edit')
    },
  })
}
</script>

<template>
  <div class="min-h-screen">
    <Navbar />

    <main class="page grid gap-6 lg:grid-cols-[1.2fr_0.8fr]">
      <section class="panel">
        <h2 class="panel-title-lg">Gemmes présentes dans le set</h2>
        <div class="mt-6 grid gap-3 sm:grid-cols-2 lg:grid-cols-3">
          <div
            v-for="gemSkin in gemSkins"
            :key="gemSkin.gemSkinId"
            class="flex items-center justify-between gap-3 rounded-xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-white/80"
          >
            <span>{{ gemSkin.name }}</span>
            <button class="btn-ghost" @click="removeGemSkinFromSet(gemSkin.gemSkinId)">
              Retirer
            </button>
          </div>
          <p v-if="(gemSkins?.length ?? 0) === 0" class="text-sm text-white/50">
            Aucune gemme dans ce set.
          </p>
        </div>
      </section>

      <section class="grid gap-6">
        <div class="panel">
          <div class="flex flex-wrap items-start justify-between gap-4">
            <div>
              <h2 class="panel-title-lg">
                Set de gemme actuelle:
                <span class="mt-1 text-2xl font-semibold text-white">{{ gemSkinSet?.name }}</span>
              </h2>
            </div>
          </div>
          <div class="mt-4 flex flex-wrap gap-2">
            <button class="btn-ghost" @click="editGemSkinSetName()">Editer</button>
            <button class="btn-ghost" @click="deleteGemSkinSet()">Supprimer</button>
          </div>
        </div>

        <div class="panel">
          <h2 class="panel-title">Ajouter une gemme</h2>
          <div class="mt-4 grid gap-3 sm:grid-cols-2">
            <button
              v-for="gemSkin in availableGemSkins"
              :key="gemSkin.gemSkinId"
              class="flex items-center justify-between gap-3 rounded-xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-white/80 transition hover:border-white/30 hover:bg-white/10"
              @click="addGemSkinToSet(gemSkin.gemSkinId)"
            >
              <span>{{ gemSkin.name }}</span>
              <span class="text-xs text-white/50">Ajouter</span>
            </button>
            <p v-if="availableGemSkins.length === 0" class="text-sm text-white/50">
              Toutes les gemmes sont déjà dans le set.
            </p>
          </div>
        </div>
      </section>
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
    </main>
  </div>
</template>
